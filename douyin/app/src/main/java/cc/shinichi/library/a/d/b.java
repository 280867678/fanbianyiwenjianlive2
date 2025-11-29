package cc.shinichi.library.a.d;

import com.bumptech.glide.load.c;
import com.bumptech.glide.util.h;
import com.bumptech.glide.util.l;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: SafeKeyGenerator.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final h<c, String> f2837a = new h<>(1000);

    public String a(c cVar) {
        String b2;
        synchronized (this.f2837a) {
            b2 = this.f2837a.b(cVar);
        }
        if (b2 == null) {
            try {
                MessageDigest instance = MessageDigest.getInstance("SHA-256");
                cVar.updateDiskCacheKey(instance);
                b2 = l.a(instance.digest());
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            synchronized (this.f2837a) {
                this.f2837a.b(cVar, b2);
            }
        }
        return b2;
    }
}
