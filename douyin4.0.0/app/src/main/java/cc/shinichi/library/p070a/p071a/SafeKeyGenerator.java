package cc.shinichi.library.p070a.p071a;

import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.util.C2279h;
import com.bumptech.glide.util.C2281l;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: cc.shinichi.library.a.a.b */
/* loaded from: classes.dex */
public class SafeKeyGenerator {

    /* renamed from: a */
    private final C2279h<AbstractC2119c, String> f10117a = new C2279h<>(1000);

    /* renamed from: a */
    public String m34246a(AbstractC2119c cVar) {
        String c;
        synchronized (this.f10117a) {
            c = this.f10117a.m27330c(cVar);
        }
        if (c == null) {
            try {
                MessageDigest instance = MessageDigest.getInstance("SHA-256");
                cVar.updateDiskCacheKey(instance);
                c = C2281l.m27304a(instance.digest());
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            synchronized (this.f10117a) {
                this.f10117a.m27332b(cVar, c);
            }
        }
        return c;
    }
}
