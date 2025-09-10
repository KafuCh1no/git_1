// DBUtil.java - 使用反射和泛型
public class DBUtil {
    private static final String URL = "jdbc:mysql://localhost:3306/farm_management";
    private static final String USER = "root";
    private static final String PASSWORD = "123456";

    static {
        try {
            Class.forName("com.mysql.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void close(Connection conn, PreparedStatement ps, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 使用反射将ResultSet转换为实体对象
    public static <T> T resultSetToEntity(ResultSet rs, Class<T> clazz) {
        try {
            T entity = clazz.newInstance();
            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            for (int i = 1; i <= columnCount; i++) {
                String columnName = metaData.getColumnName(i);
                Object value = rs.getObject(i);

                // 使用反射设置属性值
                Field field = clazz.getDeclaredField(convertColumnNameToFieldName(columnName));
                field.setAccessible(true);
                field.set(entity, value);
            }

            return entity;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static String convertColumnNameToFieldName(String columnName) {
        // 将数据库列名转换为Java字段名（下划线转驼峰）
        StringBuilder fieldName = new StringBuilder();
        boolean nextUpper = false;

        for (int i = 0; i < columnName.length(); i++) {
            char c = columnName.charAt(i);

            if (c == '_') {
                nextUpper = true;
            } else {
                if (nextUpper) {
                    fieldName.append(Character.toUpperCase(c));
                    nextUpper = false;
                } else {
                    fieldName.append(Character.toLowerCase(c));
                }
            }
        }

        return fieldName.toString();
    }
}