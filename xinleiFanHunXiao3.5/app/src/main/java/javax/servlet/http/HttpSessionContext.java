package javax.servlet.http;

import java.util.Enumeration;

/* loaded from: classes11.dex */
public interface HttpSessionContext {
    Enumeration<String> getIds();

    HttpSession getSession(String str);
}
