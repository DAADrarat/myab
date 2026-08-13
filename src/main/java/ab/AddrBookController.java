package ab;


import jakarta.servlet.RequestDispatcher;   // forward를 위한 클래스
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

// URL이 .do로 끝나는 모든 요청을 이 서블릿 하나가 받는다 (프론트 컨트롤러 패턴)
// 정적 파일(css, js, 이미지)은 톰캣이 처리하도록 남겨둠
@WebServlet("*.do")
public class AddrBookController extends HttpServlet {


	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {

		String page = "index.jsp";	
		String uri = req.getRequestURI();   
		String requestUri = uri.substring(uri.lastIndexOf("/"), uri.length());
		System.out.println("requestUri=" + requestUri);   // 콘솔 확인용
		switch (requestUri) {
		case "/form.do": {
			page = "addrbook_form.jsp";
			break;
		}
		case "/list.do": {
		    // DAO로 주소록 전체를 조회한다 (Controller는 DB를 직접 안 건드림)
		    List<AddrBookTO> list = AddrBookDAO.getList();
		    // 조회 결과를 request에 "data"라는 이름으로 담는다 (JSP가 꺼내 쓸 수 있게)
		    req.setAttribute("data", list);
		    // 목록을 출력할 화면 지정
		    page = "addrbook_list.jsp";
		    break;
		}
		case "/insert.do": {
			//① Controller가 함
		    // 폼에서 입력한 값들을 받아 AddrBookTO 객체로 만든다
		    AddrBookTO ab = makeAddrBook(req);
		    
		    // ② DAO한테 시킴 (저장)
		    // 만든 객체를 DB에 저장한다
		    AddrBookDAO.insert(ab);
		    
		    // ③ DAO한테 시킴 (조회)
		    // 저장 후 전체 목록을 다시 조회한다 (방금 넣은 것도 포함)
		    List<AddrBookTO> list = AddrBookDAO.getList();
		    
		    // ④ Controller가 함
		    // 조회 결과를 request에 담는다
		    req.setAttribute("data", list);
		    // 목록 화면으로 이동
		    page = "addrbook_list.jsp";
		    break;
		}
		default:
		}
		RequestDispatcher rd = req.getRequestDispatcher(page);
		rd.forward(req, resp);   
		  }

	// 폼에서 넘어온 파라미터를 받아 AddrBookTO 객체로 만들어 리턴한다
	private AddrBookTO makeAddrBook(HttpServletRequest req) {
	
	    AddrBookTO ab = new AddrBookTO();
	   
	    ab.setAbName(req.getParameter("abName"));
	    ab.setAbEmail(req.getParameter("abEmail"));
	    ab.setAbComdept(req.getParameter("abComdept"));
	    ab.setAbBirth(req.getParameter("abBirth"));
	    ab.setAbTel(req.getParameter("abTel"));
	    ab.setAbMemo(req.getParameter("abMemo"));
	    
	   
	    return ab;
	}
	}
	