package androidx.preference;

import a.h.c.b.g;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public class Preference implements Comparable<Preference> {

    /* renamed from: b  reason: collision with root package name */
    public Context f1793b;

    /* renamed from: c  reason: collision with root package name */
    public int f1794c;

    /* renamed from: d  reason: collision with root package name */
    public CharSequence f1795d;

    /* renamed from: e  reason: collision with root package name */
    public CharSequence f1796e;

    /* renamed from: f  reason: collision with root package name */
    public String f1797f;

    /* renamed from: g  reason: collision with root package name */
    public String f1798g;
    public boolean h;
    public boolean i;
    public boolean j;
    public Object k;
    public boolean l;
    public boolean m;
    public boolean n;
    public a o;

    /* loaded from: classes.dex */
    public interface a<T extends Preference> {
        CharSequence a(T t);
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g.a(context, R.attr.preferenceStyle, 16842894), 0);
    }

    public CharSequence a() {
        a aVar = this.o;
        return aVar != null ? aVar.a(this) : this.f1796e;
    }

    public boolean b() {
        return this.h && this.l && this.m;
    }

    public void c() {
    }

    @Override // java.lang.Comparable
    public int compareTo(Preference preference) {
        Preference preference2 = preference;
        int i = this.f1794c;
        int i2 = preference2.f1794c;
        if (i != i2) {
            return i - i2;
        }
        CharSequence charSequence = this.f1795d;
        CharSequence charSequence2 = preference2.f1795d;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference2.f1795d.toString());
    }

    public Object d(TypedArray typedArray, int i) {
        return null;
    }

    public boolean e() {
        return !b();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        CharSequence charSequence = this.f1795d;
        if (!TextUtils.isEmpty(charSequence)) {
            sb.append(charSequence);
            sb.append(' ');
        }
        CharSequence a2 = a();
        if (!TextUtils.isEmpty(a2)) {
            sb.append(a2);
            sb.append(' ');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00dc, code lost:
        if (r4.hasValue(11) != false) goto L_0x00de;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public Preference(android.content.Context r4, android.util.AttributeSet r5, int r6, int r7) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.preference.Preference.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
