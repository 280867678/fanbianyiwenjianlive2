package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.C0402a;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: androidx.constraintlayout.motion.widget.c */
/* loaded from: classes.dex */
public abstract class AbstractC0318c {

    /* renamed from: a */
    public static int f1526a = -1;

    /* renamed from: b */
    int f1527b;

    /* renamed from: c */
    int f1528c;

    /* renamed from: d */
    String f1529d = null;

    /* renamed from: e */
    protected int f1530e;

    /* renamed from: f */
    HashMap<String, C0402a> f1531f;

    public AbstractC0318c() {
        int i = f1526a;
        this.f1527b = i;
        this.f1528c = i;
    }

    /* renamed from: a */
    public abstract void mo26184a(HashMap<String, AbstractC0357r> hashMap);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public abstract void mo26183b(HashSet<String> hashSet);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public abstract void mo26182c(Context context, AttributeSet attributeSet);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m26313d(String str) {
        String str2 = this.f1529d;
        if (str2 == null || str == null) {
            return false;
        }
        return str.matches(str2);
    }

    /* renamed from: e */
    public void mo26207e(HashMap<String, Integer> hashMap) {
    }
}
