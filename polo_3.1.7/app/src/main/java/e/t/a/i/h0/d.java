package e.t.a.i.h0;

import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.utils.emoji.EmojiTrie;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: EmojiManager.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<String, b> f13881a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public static final Map<String, Set<b>> f13882b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public static final EmojiTrie f13883c;

    static {
        try {
            InputStream open = SLLiveSDK.getSingleton().getApplication().getAssets().open("emojis.json");
            List<b> b2 = c.b(open);
            for (b bVar : b2) {
                for (String str : bVar.b()) {
                    if (f13882b.get(str) == null) {
                        f13882b.put(str, new HashSet());
                    }
                    f13882b.get(str).add(bVar);
                }
                for (String str2 : bVar.a()) {
                    f13881a.put(str2, bVar);
                }
            }
            f13883c = new EmojiTrie(b2);
            open.close();
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static b a(String str) {
        if (str == null) {
            return null;
        }
        return f13883c.a(str);
    }

    public static EmojiTrie.Matches a(char[] cArr) {
        return f13883c.a(cArr);
    }
}
