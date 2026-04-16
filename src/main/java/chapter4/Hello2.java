package chapter4;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// 以下のアノテーションでURLに対応するサーブレットを起動する
@WebServlet(urlPatterns={"/chapter4/chouke"})
// HttpServlet を継承させる
public class Hello2 extends HttpServlet {
	// 親クラスであるHttpServletがもつdoGet()メソッドをオーバーロード
	public void doGet (
		HttpServletRequest request, HttpServletResponse response
	) throws ServletException, IOException {
		
		response.setContentType("text/plain; charset=UTF-8");
		
		PrintWriter out=response.getWriter();
		out.println("ちょうけ　ゆうき");
	}
}