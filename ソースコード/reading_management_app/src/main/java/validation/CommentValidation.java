package validation;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import settings.MessageSettings;
import util.Validation;
import util.ValidationUtil;

public class CommentValidation extends Validation {
	
	public CommentValidation (HttpServletRequest request){
		
		super(request);
		
	}
	
	public Map<String,String> validate() {
		
		//コメントのバリデーションチェック
		if(!ValidationUtil.isMaxLength(this.request.getParameter("comment"), 256)) {
			this.errors.put("comment", String.format(MessageSettings.MSG_LENGTH_LONG, "コメント", 256));
		}
		
		if(!ValidationUtil.isMinLength(this.request.getParameter("comment"), 1)) {
			this.errors.put("comment", String.format(MessageSettings.MSG_LENGTH_SHORT, "コメント", 1));
		}
		
		return errors;
		
	}

}
