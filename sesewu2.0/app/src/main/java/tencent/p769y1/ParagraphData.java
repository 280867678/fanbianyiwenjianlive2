package tencent.p769y1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: tencent.y1.m */
/* loaded from: classes.dex */
public class ParagraphData {

    /* renamed from: a */
    public int f26208a = 0;

    /* renamed from: b */
    public HashMap<Integer, String> f26209b = new HashMap<>();

    /* renamed from: c */
    public List<Integer> f26210c = new ArrayList();

    /* renamed from: a */
    public void m786a(String str) {
        int size = this.f26209b.size();
        if (str != null) {
            this.f26209b.put(Integer.valueOf(size), str);
            this.f26210c.add(Integer.valueOf(this.f26208a));
            this.f26208a = str.length() + this.f26208a;
        }
    }

    /* renamed from: b */
    public int m785b() {
        return this.f26209b.size();
    }

    /* renamed from: c */
    public String m784c(int i) {
        return this.f26209b.get(Integer.valueOf(i));
    }
}
