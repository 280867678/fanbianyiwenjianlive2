package p007b.p012b.p013a.p016c.p019c;

import android.util.Log;
import com.koushikdutta.async.AsyncServer;
import com.tencent.smtt.sdk.TbsListener;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Hashtable;
import p007b.p012b.p013a.AbstractC0704k;
import p007b.p012b.p013a.p014a.AbstractC0603a;
import p007b.p012b.p013a.p014a.AbstractC0608d;
import p007b.p012b.p013a.p016c.C0642b;
import p007b.p012b.p013a.p016c.C0679d;
import p007b.p012b.p013a.p016c.p017a.AbstractC0627a;

/* renamed from: b.b.a.c.c.i */
public class C0662i extends C0670q {

    /* renamed from: f */
    public static Hashtable<Integer, String> f250f = new Hashtable<>();

    /* renamed from: g */
    public ArrayList<AbstractC0704k> f251g = new ArrayList<>();

    /* renamed from: h */
    public AbstractC0608d f252h = new C0661h(this);

    /* renamed from: i */
    public AbstractC0603a f253i;

    static {
        f250f.put(200, "OK");
        f250f.put(Integer.valueOf((int) TbsListener.ErrorCode.APK_PATH_ERROR), "Accepted");
        f250f.put(Integer.valueOf((int) TbsListener.ErrorCode.UNZIP_IO_ERROR), "Partial Content");
        f250f.put(101, "Switching Protocols");
        f250f.put(301, "Moved Permanently");
        f250f.put(Integer.valueOf((int) TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY), "Found");
        f250f.put(Integer.valueOf((int) TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE), "Not Modified");
        f250f.put(Integer.valueOf((int) TbsListener.ErrorCode.INFO_CODE_BASE), "Bad Request");
        f250f.put(Integer.valueOf((int) TbsListener.ErrorCode.INFO_DISABLE_X5), "Not Found");
        f250f.put(500, "Internal Server Error");
    }

    /* renamed from: a */
    public static String m215a(int i) {
        String str = f250f.get(Integer.valueOf(i));
        return str == null ? "Unknown" : str;
    }

    /* renamed from: a */
    public AbstractC0627a mo11361a(C0642b bVar) {
        return new C0678u(bVar.mo11333b("Content-Type"));
    }

    /* renamed from: a */
    public AbstractC0704k mo11362a(AsyncServer asyncServer, int i) {
        return asyncServer.mo34555a((InetAddress) null, i, this.f252h);
    }

    /* renamed from: a */
    public void mo11363a(AbstractC0603a aVar) {
        this.f253i = aVar;
    }

    /* renamed from: a */
    public void mo11364a(AbstractC0676s sVar, AbstractC0663j jVar, AbstractC0667n nVar) {
        if (sVar != null) {
            try {
                sVar.mo11403a(jVar, nVar);
            } catch (Exception e) {
                Log.e("AsyncHttpServer", "request callback raised uncaught exception. Catching versus crashing process", e);
                nVar.mo11384a(500);
                nVar.end();
            }
        }
    }

    /* renamed from: a */
    public final void mo11365a(Exception exc) {
        AbstractC0603a aVar = this.f253i;
        if (aVar != null) {
            aVar.mo11271a(exc);
        }
    }

    /* renamed from: a */
    public boolean mo11366a(AbstractC0663j jVar, AbstractC0667n nVar) {
        return C0679d.m289a(nVar.mo11385b(), jVar.mo11372i());
    }

    /* renamed from: a */
    public boolean mo11367a(AbstractC0667n nVar) {
        return nVar.mo11383a() == 101;
    }

    /* renamed from: b */
    public AbstractC0704k mo11368b(int i) {
        return mo11362a(AsyncServer.m1952c(), i);
    }

    /* renamed from: b */
    public boolean mo11369b(AbstractC0663j jVar, AbstractC0667n nVar) {
        return false;
    }

    /* renamed from: c */
    public void mo11370c(AbstractC0663j jVar, AbstractC0667n nVar) {
    }
}
