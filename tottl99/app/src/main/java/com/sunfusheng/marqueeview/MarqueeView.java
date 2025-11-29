package com.sunfusheng.marqueeview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.ViewFlipper;
import androidx.core.content.p005d.C0466f;
import java.util.ArrayList;
import java.util.List;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class MarqueeView<T> extends ViewFlipper {

    /* renamed from: a */
    private int f23342a;

    /* renamed from: b */
    private boolean f23343b;

    /* renamed from: c */
    private int f23344c;

    /* renamed from: d */
    private int f23345d;

    /* renamed from: e */
    private int f23346e;

    /* renamed from: f */
    private boolean f23347f;

    /* renamed from: g */
    private int f23348g;

    /* renamed from: h */
    private int f23349h;

    /* renamed from: i */
    private Typeface f23350i;

    /* renamed from: j */
    private int f23351j;

    /* renamed from: k */
    private int f23352k;

    /* renamed from: l */
    private List<T> f23353l;

    /* renamed from: m */
    private AbstractC6316a f23354m;

    /* renamed from: n */
    private boolean f23355n;

    /* renamed from: com.sunfusheng.marqueeview.MarqueeView$a */
    /* loaded from: classes.dex */
    public interface AbstractC6316a {
    }

    public MarqueeView(Context context) {
        this(context, null);
    }

    public MarqueeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23342a = 3000;
        this.f23343b = false;
        this.f23344c = IjkMediaCodecInfo.RANK_MAX;
        this.f23345d = 14;
        this.f23346e = -16777216;
        this.f23347f = false;
        this.f23348g = 19;
        this.f23349h = 0;
        this.f23351j = C6317a.f23356a;
        this.f23352k = C6317a.f23363h;
        this.f23353l = new ArrayList();
        this.f23355n = false;
        m27254a(context, attributeSet, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m27254a(Context context, AttributeSet attributeSet, int i) {
        int i2;
        int i3;
        int i4;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6318b.f23366C, i, 0);
        this.f23342a = obtainStyledAttributes.getInteger(C6318b.f23371H, this.f23342a);
        int i5 = C6318b.f23367D;
        this.f23343b = obtainStyledAttributes.hasValue(i5);
        this.f23344c = obtainStyledAttributes.getInteger(i5, this.f23344c);
        this.f23347f = obtainStyledAttributes.getBoolean(C6318b.f23372I, false);
        int i6 = C6318b.f23374K;
        if (obtainStyledAttributes.hasValue(i6)) {
            int dimension = (int) obtainStyledAttributes.getDimension(i6, this.f23345d);
            this.f23345d = dimension;
            this.f23345d = C6319c.m27255a(context, dimension);
        }
        this.f23346e = obtainStyledAttributes.getColor(C6318b.f23373J, this.f23346e);
        int resourceId = obtainStyledAttributes.getResourceId(C6318b.f23369F, 0);
        if (resourceId != 0) {
            this.f23350i = C0466f.m2521b(context, resourceId);
        }
        int i7 = obtainStyledAttributes.getInt(C6318b.f23370G, 0);
        if (i7 == 0) {
            i2 = 19;
        } else if (i7 != 1) {
            if (i7 == 2) {
                i2 = 21;
            }
            i3 = C6318b.f23368E;
            if (obtainStyledAttributes.hasValue(i3)) {
                int i8 = obtainStyledAttributes.getInt(i3, this.f23349h);
                this.f23349h = i8;
                if (i8 != 0) {
                    if (i8 == 1) {
                        this.f23351j = C6317a.f23362g;
                        i4 = C6317a.f23357b;
                    } else if (i8 != 2) {
                        if (i8 == 3) {
                            this.f23351j = C6317a.f23358c;
                            i4 = C6317a.f23361f;
                        }
                        obtainStyledAttributes.recycle();
                        setFlipInterval(this.f23342a);
                    } else {
                        this.f23351j = C6317a.f23360e;
                        i4 = C6317a.f23359d;
                    }
                    this.f23352k = i4;
                    obtainStyledAttributes.recycle();
                    setFlipInterval(this.f23342a);
                }
            }
            this.f23351j = C6317a.f23356a;
            i4 = C6317a.f23363h;
            this.f23352k = i4;
            obtainStyledAttributes.recycle();
            setFlipInterval(this.f23342a);
        } else {
            i2 = 17;
        }
        this.f23348g = i2;
        i3 = C6318b.f23368E;
        if (obtainStyledAttributes.hasValue(i3)) {
        }
        this.f23351j = C6317a.f23356a;
        i4 = C6317a.f23363h;
        this.f23352k = i4;
        obtainStyledAttributes.recycle();
        setFlipInterval(this.f23342a);
    }

    public List<T> getMessages() {
        return this.f23353l;
    }

    public int getPosition() {
        return ((Integer) getCurrentView().getTag()).intValue();
    }

    public void setMessages(List<T> list) {
        this.f23353l = list;
    }

    public void setOnItemClickListener(AbstractC6316a abstractC6316a) {
        this.f23354m = abstractC6316a;
    }

    public void setTypeface(Typeface typeface) {
        this.f23350i = typeface;
    }
}
