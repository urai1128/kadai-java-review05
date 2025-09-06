import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Review05 {
    public static void main(String[] args) {
        System.out.print("検索キーワードを入力してください > ");
        String line = keyIn();  // キーボード入力（文字列）
        int id = Integer.parseInt(line);  // 数値に変換

        String url = "jdbc:mysql://localhost:3306/kadaidb";
        String user = "root";
        String password = "souma1128";

        String sql = "SELECT * FROM person WHERE id = ?";

        try (
            Connection conn = DriverManager.getConnection(url, user, password);
            PreparedStatement pstmt = conn.prepareStatement(sql)
        ) {
            // 入力値をセット
            pstmt.setInt(1, id);

            // SQL実行
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                // データがあれば表示
                System.out.println(rs.getString("name"));
                System.out.println(rs.getInt("age"));
            } else {
                // データがなければメッセージ
                System.out.println("該当データなし");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // キーボード入力メソッド
    private static String keyIn() {
        String line = null;
        try {
            BufferedReader key = new BufferedReader(new InputStreamReader(System.in));
            line = key.readLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return line;
    }
}
