package com.sunfusheng.marqueeview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.ViewFlipper;
import androidx.core.content.p005d.C0477f;
import java.util.ArrayList;
import java.util.List;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class MarqueeView<T> extends ViewFlipper {

    /* renamed from: a */
    private int f25499a;

    /* renamed from: b */
    private boolean f25500b;

    /* renamed from: c */
    private int f25501c;

    /* renamed from: d */
    private int f25502d;

    /* renamed from: e */
    private int f25503e;

    /* renamed from: f */
    private boolean f25504f;

    /* renamed from: g */
    private int f25505g;

    /* renamed from: h */
    private int f25506h;

    /* renamed from: i */
    private Typeface f25507i;

    /* renamed from: j */
    private int f25508j;

    /* renamed from: k */
    private int f25509k;

    /* renamed from: l */
    private List<T> f25510l;

    /* renamed from: m */
    private AbstractC6343a f25511m;

    /* renamed from: n */
    private boolean f25512n;

    /* renamed from: com.sunfusheng.marqueeview.MarqueeView$a */
    /* loaded from: classes.dex */
    public interface AbstractC6343a {
    }

    public MarqueeView(Context context) {
        this(context, null);
    }

    public MarqueeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25499a = 3000;
        this.f25500b = false;
        this.f25501c = IjkMediaCodecInfo.RANK_MAX;
        this.f25502d = 14;
        this.f25503e = -16777216;
        this.f25504f = false;
        this.f25505g = 19;
        this.f25506h = 0;
        this.f25508j = C6344a.f25513a;
        this.f25509k = C6344a.f25520h;
        this.f25510l = new ArrayList();
        this.f25512n = false;
        m4830a(context, attributeSet, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m4830a(Context context, AttributeSet attributeSet, int i) {
        int i2;
        int i3;
        int i4;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6345b.f25523C, i, 0);
        this.f25499a = obtainStyledAttributes.getInteger(C6345b.f25528H, this.f25499a);
        int i5 = C6345b.f25524D;
        this.f25500b = obtainStyledAttributes.hasValue(i5);
        this.f25501c = obtainStyledAttributes.getInteger(i5, this.f25501c);
        this.f25504f = obtainStyledAttributes.getBoolean(C6345b.f25529I, false);
        int i6 = C6345b.f25531K;
        if (obtainStyledAttributes.hasValue(i6)) {
            int dimension = (int) obtainStyledAttributes.getDimension(i6, this.f25502d);
            this.f25502d = dimension;
            this.f25502d = C6346c.m4829a(context, dimension);
        }
        this.f25503e = obtainStyledAttributes.getColor(C6345b.f25530J, this.f25503e);
        int resourceId = obtainStyledAttributes.getResourceId(C6345b.f25526F, 0);
        if (resourceId != 0) {
            this.f25507i = C0477f.m24592b(context, resourceId);
        }
        int i7 = obtainStyledAttributes.getInt(C6345b.f25527G, 0);
        if (i7 == 0) {
            i2 = 19;
        } else if (i7 != 1) {
            if (i7 == 2) {
                i2 = 21;
            }
            i3 = C6345b.f25525E;
            if (obtainStyledAttributes.hasValue(i3)) {
                int i8 = obtainStyledAttributes.getInt(i3, this.f25506h);
                this.f25506h = i8;
                if (i8 != 0) {
                    if (i8 == 1) {
                        this.f25508j = C6344a.f25519g;
                        i4 = C6344a.f25514b;
                    } else if (i8 != 2) {
                        if (i8 == 3) {
                            this.f25508j = C6344a.f25515c;
                            i4 = C6344a.f25518f;
                        }
                        obtainStyledAttributes.recycle();
                        setFlipInterval(this.f25499a);
                    } else {
                        this.f25508j = C6344a.f25517e;
                        i4 = C6344a.f25516d;
                    }
                    this.f25509k = i4;
                    obtainStyledAttributes.recycle();
                    setFlipInterval(this.f25499a);
                }
            }
            this.f25508j = C6344a.f25513a;
            i4 = C6344a.f25520h;
            this.f25509k = i4;
            obtainStyledAttributes.recycle();
            setFlipInterval(this.f25499a);
        } else {
            i2 = 17;
        }
        this.f25505g = i2;
        i3 = C6345b.f25525E;
        if (obtainStyledAttributes.hasValue(i3)) {
        }
        this.f25508j = C6344a.f25513a;
        i4 = C6344a.f25520h;
        this.f25509k = i4;
        obtainStyledAttributes.recycle();
        setFlipInterval(this.f25499a);
    }

    public List<T> getMessages() {
        return this.f25510l;
    }

    public int getPosition() {
        return ((Integer) getCurrentView().getTag()).intValue();
    }

    public void setMessages(List<T> list) {
        this.f25510l = list;
    }

    public void setOnItemClickListener(AbstractC6343a abstractC6343a) {
        this.f25511m = abstractC6343a;
    }

    public void setTypeface(Typeface typeface) {
        this.f25507i = typeface;
    }
}
