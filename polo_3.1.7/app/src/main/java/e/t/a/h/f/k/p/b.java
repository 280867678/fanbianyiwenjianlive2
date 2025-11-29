package e.t.a.h.f.k.p;

import android.view.View;
import com.slzhibo.library.ui.view.widget.flexbox.FlexItem;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FlexLine.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: e  reason: collision with root package name */
    public int f13534e;

    /* renamed from: f  reason: collision with root package name */
    public int f13535f;

    /* renamed from: g  reason: collision with root package name */
    public int f13536g;

    /* renamed from: h  reason: collision with root package name */
    public int f13537h;

    /* renamed from: i  reason: collision with root package name */
    public int f13538i;
    public float j;
    public float k;
    public int l;
    public int m;
    public int o;
    public int p;

    /* renamed from: a  reason: collision with root package name */
    public int f13530a = Integer.MAX_VALUE;

    /* renamed from: b  reason: collision with root package name */
    public int f13531b = Integer.MAX_VALUE;

    /* renamed from: c  reason: collision with root package name */
    public int f13532c = Integer.MIN_VALUE;

    /* renamed from: d  reason: collision with root package name */
    public int f13533d = Integer.MIN_VALUE;
    public List<Integer> n = new ArrayList();

    public int a() {
        return this.f13536g;
    }

    public int b() {
        return this.f13537h;
    }

    public int c() {
        return this.f13537h - this.f13538i;
    }

    public void a(View view, int i2, int i3, int i4, int i5) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        this.f13530a = Math.min(this.f13530a, (view.getLeft() - flexItem.e()) - i2);
        this.f13531b = Math.min(this.f13531b, (view.getTop() - flexItem.f()) - i3);
        this.f13532c = Math.max(this.f13532c, view.getRight() + flexItem.i() + i4);
        this.f13533d = Math.max(this.f13533d, view.getBottom() + flexItem.d() + i5);
    }
}
