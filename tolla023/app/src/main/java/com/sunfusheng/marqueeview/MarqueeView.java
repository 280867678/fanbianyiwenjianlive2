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
    private int f26257a;

    /* renamed from: b */
    private boolean f26258b;

    /* renamed from: c */
    private int f26259c;

    /* renamed from: d */
    private int f26260d;

    /* renamed from: e */
    private int f26261e;

    /* renamed from: f */
    private boolean f26262f;

    /* renamed from: g */
    private int f26263g;

    /* renamed from: h */
    private int f26264h;

    /* renamed from: i */
    private Typeface f26265i;

    /* renamed from: j */
    private int f26266j;

    /* renamed from: k */
    private int f26267k;

    /* renamed from: l */
    private List<T> f26268l;

    /* renamed from: m */
    private AbstractC6685a f26269m;

    /* renamed from: n */
    private boolean f26270n;

    /* renamed from: com.sunfusheng.marqueeview.MarqueeView$a */
    /* loaded from: classes.dex */
    public interface AbstractC6685a {
    }

    public MarqueeView(Context context) {
        this(context, null);
    }

    public MarqueeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26257a = 3000;
        this.f26258b = false;
        this.f26259c = IjkMediaCodecInfo.RANK_MAX;
        this.f26260d = 14;
        this.f26261e = -16777216;
        this.f26262f = false;
        this.f26263g = 19;
        this.f26264h = 0;
        this.f26266j = C6686a.f26271a;
        this.f26267k = C6686a.f26278h;
        this.f26268l = new ArrayList();
        this.f26270n = false;
        m4959a(context, attributeSet, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m4959a(Context context, AttributeSet attributeSet, int i) {
        int i2;
        int i3;
        int i4;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6687b.f26281C, i, 0);
        this.f26257a = obtainStyledAttributes.getInteger(C6687b.f26286H, this.f26257a);
        int i5 = C6687b.f26282D;
        this.f26258b = obtainStyledAttributes.hasValue(i5);
        this.f26259c = obtainStyledAttributes.getInteger(i5, this.f26259c);
        this.f26262f = obtainStyledAttributes.getBoolean(C6687b.f26287I, false);
        int i6 = C6687b.f26289K;
        if (obtainStyledAttributes.hasValue(i6)) {
            int dimension = (int) obtainStyledAttributes.getDimension(i6, this.f26260d);
            this.f26260d = dimension;
            this.f26260d = C6688c.m4958a(context, dimension);
        }
        this.f26261e = obtainStyledAttributes.getColor(C6687b.f26288J, this.f26261e);
        int resourceId = obtainStyledAttributes.getResourceId(C6687b.f26284F, 0);
        if (resourceId != 0) {
            this.f26265i = C0477f.m25627b(context, resourceId);
        }
        int i7 = obtainStyledAttributes.getInt(C6687b.f26285G, 0);
        if (i7 == 0) {
            i2 = 19;
        } else if (i7 != 1) {
            if (i7 == 2) {
                i2 = 21;
            }
            i3 = C6687b.f26283E;
            if (obtainStyledAttributes.hasValue(i3)) {
                int i8 = obtainStyledAttributes.getInt(i3, this.f26264h);
                this.f26264h = i8;
                if (i8 != 0) {
                    if (i8 == 1) {
                        this.f26266j = C6686a.f26277g;
                        i4 = C6686a.f26272b;
                    } else if (i8 != 2) {
                        if (i8 == 3) {
                            this.f26266j = C6686a.f26273c;
                            i4 = C6686a.f26276f;
                        }
                        obtainStyledAttributes.recycle();
                        setFlipInterval(this.f26257a);
                    } else {
                        this.f26266j = C6686a.f26275e;
                        i4 = C6686a.f26274d;
                    }
                    this.f26267k = i4;
                    obtainStyledAttributes.recycle();
                    setFlipInterval(this.f26257a);
                }
            }
            this.f26266j = C6686a.f26271a;
            i4 = C6686a.f26278h;
            this.f26267k = i4;
            obtainStyledAttributes.recycle();
            setFlipInterval(this.f26257a);
        } else {
            i2 = 17;
        }
        this.f26263g = i2;
        i3 = C6687b.f26283E;
        if (obtainStyledAttributes.hasValue(i3)) {
        }
        this.f26266j = C6686a.f26271a;
        i4 = C6686a.f26278h;
        this.f26267k = i4;
        obtainStyledAttributes.recycle();
        setFlipInterval(this.f26257a);
    }

    public List<T> getMessages() {
        return this.f26268l;
    }

    public int getPosition() {
        return ((Integer) getCurrentView().getTag()).intValue();
    }

    public void setMessages(List<T> list) {
        this.f26268l = list;
    }

    public void setOnItemClickListener(AbstractC6685a abstractC6685a) {
        this.f26269m = abstractC6685a;
    }

    public void setTypeface(Typeface typeface) {
        this.f26265i = typeface;
    }
}
