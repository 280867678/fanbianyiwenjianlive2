package p067e.slzhibo.library.utils.p433h0;

import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.utils.emoji.EmojiTrie;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: e.t.a.i.h0.d */
/* loaded from: classes2.dex */
public class EmojiManager {

    /* renamed from: a */
    public static final Map<String, Emoji> f20083a = new HashMap();

    /* renamed from: b */
    public static final Map<String, Set<Emoji>> f20084b = new HashMap();

    /* renamed from: c */
    public static final EmojiTrie f20085c;

    static {
        try {
            InputStream open = SLLiveSDK.getSingleton().getApplication().getAssets().open("emojis.json");
            List<Emoji> b = EmojiLoader.m1510b(open);
            for (Emoji bVar : b) {
                for (String str : bVar.m1515b()) {
                    if (f20084b.get(str) == null) {
                        f20084b.put(str, new HashSet());
                    }
                    f20084b.get(str).add(bVar);
                }
                for (String str2 : bVar.m1517a()) {
                    f20083a.put(str2, bVar);
                }
            }
            f20085c = new EmojiTrie(b);
            open.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public static Emoji m1509a(String str) {
        if (str == null) {
            return null;
        }
        return f20085c.m13148a(str);
    }

    /* renamed from: a */
    public static EmojiTrie.Matches m1508a(char[] cArr) {
        return f20085c.m13147a(cArr);
    }
}
