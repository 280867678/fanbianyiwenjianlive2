package b.b.a.c.c;

import android.annotation.TargetApi;
import android.util.Log;
import b.b.a.AbstractC0091k;
import b.b.a.a.a;
import b.b.a.a.d;
import b.b.a.c.b;
import com.koushikdutta.async.AsyncServer;
import com.tencent.smtt.sdk.TbsListener;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Hashtable;

@TargetApi(5)
/* loaded from: classes2.dex */
public class i extends q {
    public static Hashtable<Integer, String> f = new Hashtable<>();
    public ArrayList<AbstractC0091k> g = new ArrayList<>();
    public d h = new h(this);
    public a i;

    static {
        f.put(200, "OK");
        f.put(Integer.valueOf((int) TbsListener.ErrorCode.APK_PATH_ERROR), "Accepted");
        f.put(Integer.valueOf((int) TbsListener.ErrorCode.UNZIP_IO_ERROR), "Partial Content");
        f.put(101, "Switching Protocols");
        f.put(301, "Moved Permanently");
        f.put(Integer.valueOf((int) TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY), "Found");
        f.put(Integer.valueOf((int) TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE), "Not Modified");
        f.put(Integer.valueOf((int) TbsListener.ErrorCode.INFO_CODE_BASE), "Bad Request");
        f.put(Integer.valueOf((int) TbsListener.ErrorCode.INFO_DISABLE_X5), "Not Found");
        f.put(500, "Internal Server Error");
    }

    public static String a(int i) {
        String str = f.get(Integer.valueOf(i));
        return str == null ? "Unknown" : str;
    }

    public b.b.a.c.a.a a(b bVar) {
        return new u(bVar.b("Content-Type"));
    }

    public AbstractC0091k a(AsyncServer asyncServer, int i) {
        return asyncServer.a((InetAddress) null, i, this.h);
    }

    public void a(a aVar) {
        this.i = aVar;
    }

    public void a(s sVar, j jVar, n nVar) {
        if (sVar != null) {
            try {
                sVar.a(jVar, nVar);
            } catch (Exception e) {
                Log.e("AsyncHttpServer", "request callback raised uncaught exception. Catching versus crashing process", e);
                nVar.a(500);
                nVar.end();
            }
        }
    }

    public final void a(Exception exc) {
        a aVar = this.i;
        if (aVar != null) {
            aVar.a(exc);
        }
    }

    public boolean a(j jVar, n nVar) {
        return b.b.a.c.d.a(nVar.b(), jVar.i());
    }

    public boolean a(n nVar) {
        return nVar.a() == 101;
    }

    public AbstractC0091k b(int i) {
        return a(AsyncServer.c(), i);
    }

    public boolean b(j jVar, n nVar) {
        return false;
    }

    public void c(j jVar, n nVar) {
    }
}
