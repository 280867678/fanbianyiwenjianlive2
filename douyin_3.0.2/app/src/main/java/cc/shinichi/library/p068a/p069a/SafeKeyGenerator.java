package cc.shinichi.library.p068a.p069a;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.C1994h;
import com.bumptech.glide.util.C1996l;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: cc.shinichi.library.a.a.b */
/* loaded from: classes.dex */
public class SafeKeyGenerator {

    /* renamed from: a */
    private final C1994h<Key, String> f8593a = new C1994h<>(1000);

    /* renamed from: a */
    public String m30389a(Key cVar) {
        String c;
        synchronized (this.f8593a) {
            c = this.f8593a.m24197c(cVar);
        }
        if (c == null) {
            try {
                MessageDigest instance = MessageDigest.getInstance("SHA-256");
                cVar.updateDiskCacheKey(instance);
                c = C1996l.m24171a(instance.digest());
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            synchronized (this.f8593a) {
                this.f8593a.m24199b(cVar, c);
            }
        }
        return c;
    }
}
