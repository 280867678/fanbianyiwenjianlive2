package com.fanchen.imovie.view.dropdown;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import com.fanchen.imovie.view.dropdown.DropdownListView;
import com.tencent.smtt.sdk.WebView;
import java.util.ArrayList;
import java.util.List;
import us.ljj.vip01.C5413R;

/* loaded from: classes.dex */
public class DropdownLayout extends FrameLayout {

    /* renamed from: A */
    public int f12997A;

    /* renamed from: B */
    public int f12998B;

    /* renamed from: C */
    public int f12999C;

    /* renamed from: D */
    public int f13000D;

    /* renamed from: E */
    public int f13001E;

    /* renamed from: F */
    public int f13002F;

    /* renamed from: G */
    public int f13003G;

    /* renamed from: H */
    public int f13004H;

    /* renamed from: I */
    public int f13005I;

    /* renamed from: J */
    public int f13006J;

    /* renamed from: K */
    public int f13007K;

    /* renamed from: L */
    public int f13008L;

    /* renamed from: M */
    public int f13009M;

    /* renamed from: N */
    public View f13010N;

    /* renamed from: O */
    public List<DropdownButton> f13011O;

    /* renamed from: P */
    public List<DropdownListView> f13012P;

    /* renamed from: Q */
    public List<List<DropdownItemObject>> f13013Q;

    /* renamed from: R */
    public Animation f13014R;

    /* renamed from: S */
    public Animation f13015S;

    /* renamed from: T */
    public Animation f13016T;

    /* renamed from: U */
    public DropdownButtonsController f13017U;

    /* renamed from: V */
    public int f13018V;

    /* renamed from: W */
    public OnDropdownListListener f13019W;

    /* renamed from: a */
    public Context f13020a;

    /* renamed from: b */
    public boolean f13021b;

    /* renamed from: c */
    public boolean f13022c;

    /* renamed from: d */
    public int f13023d;

    /* renamed from: e */
    public String f13024e;

    /* renamed from: f */
    public String f13025f;

    /* renamed from: g */
    public int f13026g;

    /* renamed from: h */
    public int f13027h;

    /* renamed from: i */
    public int f13028i;

    /* renamed from: j */
    public int f13029j;

    /* renamed from: k */
    public int f13030k;

    /* renamed from: l */
    public int f13031l;

    /* renamed from: m */
    public int f13032m;

    /* renamed from: n */
    public int f13033n;

    /* renamed from: o */
    public int f13034o;

    /* renamed from: p */
    public int f13035p;

    /* renamed from: q */
    public int f13036q;

    /* renamed from: r */
    public int f13037r;

    /* renamed from: s */
    public int f13038s;

    /* renamed from: t */
    public int f13039t;

    /* renamed from: u */
    public int f13040u;

    /* renamed from: v */
    public int f13041v;

    /* renamed from: w */
    public int f13042w;

    /* renamed from: x */
    public int f13043x;

    /* renamed from: y */
    public int f13044y;

    /* renamed from: z */
    public int f13045z;

    /* renamed from: com.fanchen.imovie.view.dropdown.DropdownLayout$1 */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC29371 implements View.OnClickListener {
        public final /* synthetic */ DropdownLayout this$0;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.this$0.m31460a(view);
        }
    }

    /* loaded from: classes.dex */
    public class DropdownButtonsController implements DropdownListView.Container {

        /* renamed from: a */
        public DropdownListView f13046a;

        /* renamed from: com.fanchen.imovie.view.dropdown.DropdownLayout$DropdownButtonsController$1  reason: invalid class name */
        /* loaded from: classes.dex */
        public class animationAnimation$AnimationListenerC29381 implements Animation.AnimationListener {
            public final /* synthetic */ DropdownButtonsController this$1;

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (this.this$1.f13046a == null) {
                    this.this$1.m31450a();
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        }

        public DropdownButtonsController() {
        }

        @Override // com.fanchen.imovie.view.dropdown.DropdownListView.Container
        /* renamed from: b */
        public void mo31441b(DropdownListView dropdownListView) {
            DropdownListView dropdownListView2 = this.f13046a;
            if (dropdownListView2 != null) {
                dropdownListView2.clearAnimation();
                if (DropdownLayout.this.f13021b) {
                    this.f13046a.startAnimation(DropdownLayout.this.f13015S);
                }
                this.f13046a.setVisibility(8);
                this.f13046a.f13059e.setChecked(false);
            }
            this.f13046a = dropdownListView;
            DropdownLayout.this.f13010N.clearAnimation();
            DropdownLayout.this.f13010N.setVisibility(0);
            this.f13046a.clearAnimation();
            if (DropdownLayout.this.f13021b) {
                this.f13046a.startAnimation(DropdownLayout.this.f13014R);
            }
            this.f13046a.setVisibility(0);
            this.f13046a.f13059e.setChecked(true);
            if (DropdownLayout.this.f13019W != null) {
                DropdownLayout.this.f13019W.m31448a();
            }
        }

        @Override // com.fanchen.imovie.view.dropdown.DropdownListView.Container
        public void hide() {
            DropdownListView dropdownListView = this.f13046a;
            if (dropdownListView != null) {
                dropdownListView.clearAnimation();
                if (DropdownLayout.this.f13021b) {
                    this.f13046a.startAnimation(DropdownLayout.this.f13015S);
                }
                this.f13046a.f13059e.setChecked(false);
                DropdownLayout.this.f13010N.clearAnimation();
                if (DropdownLayout.this.f13021b) {
                    DropdownLayout.this.f13010N.startAnimation(DropdownLayout.this.f13016T);
                }
            }
            this.f13046a = null;
            if (!DropdownLayout.this.f13021b) {
                m31450a();
            }
            if (DropdownLayout.this.f13019W != null) {
                DropdownLayout.this.f13019W.m31446b();
            }
        }

        @Override // com.fanchen.imovie.view.dropdown.DropdownListView.Container
        /* renamed from: a */
        public void mo31442a(DropdownListView dropdownListView) {
            if (DropdownLayout.this.f13019W != null) {
                int indexOf = DropdownLayout.this.f13012P.indexOf(dropdownListView);
                DropdownItemObject dropdownItemObject = dropdownListView.f13057c;
                DropdownLayout.this.f13019W.m31447a(indexOf, dropdownItemObject.f12993a, dropdownItemObject.f12994b, dropdownItemObject.f12995c);
            }
        }

        /* renamed from: a */
        public void m31450a() {
            for (DropdownButton dropdownButton : DropdownLayout.this.f13011O) {
                dropdownButton.setChecked(false);
            }
            for (DropdownListView dropdownListView : DropdownLayout.this.f13012P) {
                dropdownListView.setVisibility(8);
                dropdownListView.clearAnimation();
            }
            DropdownLayout.this.f13010N.setVisibility(8);
            DropdownLayout.this.f13010N.clearAnimation();
        }
    }

    /* loaded from: classes.dex */
    public interface OnDropdownListListener {
        /* renamed from: a */
        void m31448a();

        /* renamed from: a */
        void m31447a(int i, int i2, String str, String str2);

        /* renamed from: b */
        void m31446b();
    }

    public DropdownLayout(Context context) {
        super(context);
        this.f13021b = true;
        this.f13022c = false;
        this.f13023d = 1;
        this.f13024e = null;
        this.f13025f = null;
        this.f13026g = -1;
        this.f13027h = (int) TypedValue.applyDimension(1, 48.0f, getResources().getDisplayMetrics());
        this.f13028i = -3355444;
        this.f13029j = (int) TypedValue.applyDimension(1, 0.5f, getResources().getDisplayMetrics());
        this.f13030k = (int) TypedValue.applyDimension(1, 18.0f, getResources().getDisplayMetrics());
        this.f13031l = -1;
        this.f13032m = -1;
        this.f13033n = -1;
        this.f13034o = -1;
        this.f13035p = -1;
        this.f13036q = -1;
        this.f13037r = -1;
        this.f13038s = -1;
        this.f13039t = -3355444;
        this.f13040u = -1;
        this.f13041v = (int) TypedValue.applyDimension(1, 0.5f, getResources().getDisplayMetrics());
        this.f13042w = Color.parseColor("#80000000");
        this.f13043x = -1;
        this.f13044y = -1;
        this.f13045z = -1;
        this.f12997A = -1;
        this.f12998B = -1;
        this.f12999C = -1;
        this.f13000D = -1;
        this.f13001E = -1;
        this.f13002F = -1;
        this.f13003G = -1;
        this.f13004H = -1;
        this.f13005I = -1;
        this.f13006J = -1;
        this.f13007K = -1;
        this.f13008L = -1;
        this.f13009M = -1;
        this.f13011O = new ArrayList();
        this.f13012P = new ArrayList();
        this.f13013Q = new ArrayList();
        this.f13017U = new DropdownButtonsController();
        this.f13018V = 0;
        this.f13020a = context;
    }

    private void setDropdownButtonStyle(DropdownButton dropdownButton) {
        int i = this.f13031l;
        if (i != -1) {
            dropdownButton.setTextSize(i);
        }
        int i2 = this.f13032m;
        if (i2 != -1) {
            dropdownButton.setTextNormalColor(i2);
        }
        int i3 = this.f13033n;
        if (i3 != -1) {
            dropdownButton.setTextSelectedColor(i3);
        }
        int i4 = this.f13035p;
        if (i4 != -1) {
            dropdownButton.setNormalDrawableResId(i4);
        }
        int i5 = this.f13034o;
        if (i5 != -1) {
            dropdownButton.setSelectedDrawableResId(i5);
        }
        int i6 = this.f13038s;
        if (i6 != -1) {
            dropdownButton.setBottomLineColor(i6);
        }
        int i7 = this.f13036q;
        if (i7 != -1) {
            dropdownButton.setBottomLineWidth(i7);
        }
        int i8 = this.f13037r;
        if (i8 != -1) {
            dropdownButton.setBottomLineHeight(i8);
        }
    }

    private void setDropdownListAndItemViewStyle(DropdownListView dropdownListView) {
        dropdownListView.setOnlyShowOne(this.f13022c);
        String str = this.f13024e;
        if (str != null) {
            dropdownListView.setTopBtnTextPrefix(str);
        }
        String str2 = this.f13025f;
        if (str2 != null) {
            dropdownListView.setTopBtnTextSuffix(str2);
        }
        int i = this.f13043x;
        if (i != -1) {
            dropdownListView.setListMaxHeight(i);
        }
        int i2 = this.f13044y;
        if (i2 != -1) {
            dropdownListView.setItemPaddingLeft(i2);
        }
        int i3 = this.f13045z;
        if (i3 != -1) {
            dropdownListView.setItemPaddingRight(i3);
        }
        int i4 = this.f12997A;
        if (i4 != -1) {
            dropdownListView.setItemHeight(i4);
        }
        int i5 = this.f12998B;
        if (i5 != -1) {
            dropdownListView.setItemTextSize(i5);
        }
        int i6 = this.f12999C;
        if (i6 != -1) {
            dropdownListView.setItemTextNormalColor(i6);
        }
        int i7 = this.f13000D;
        if (i7 != -1) {
            dropdownListView.setItemTextSelectedColor(i7);
        }
        int i8 = this.f13001E;
        if (i8 != -1) {
            dropdownListView.setItemNormalBg(i8);
        }
        int i9 = this.f13002F;
        if (i9 != -1) {
            dropdownListView.setItemSelectedBg(i9);
        }
        int i10 = this.f13003G;
        if (i10 != -1) {
            dropdownListView.setItemNormalDrawableResId(i10);
        }
        int i11 = this.f13004H;
        if (i11 != -1) {
            dropdownListView.setItemSelectedDrawableResId(i11);
        }
        int i12 = this.f13005I;
        if (i12 != -1) {
            if (i12 == 0) {
                this.f13005I = 17;
            } else if (i12 == 1) {
                this.f13005I = 19;
            } else if (i12 == 2) {
                this.f13005I = 21;
            }
            dropdownListView.setItemTextGravity(this.f13005I);
        }
        int i13 = this.f13006J;
        if (i13 != -1) {
            dropdownListView.setItemBottomLineHeight(i13);
        }
        int i14 = this.f13007K;
        if (i14 != -1) {
            dropdownListView.setItemBottomLineMarginLeft(i14);
        }
        int i15 = this.f13008L;
        if (i15 != -1) {
            dropdownListView.setItemBottomLineMarginRight(i15);
        }
        int i16 = this.f13009M;
        if (i16 != -1) {
            dropdownListView.setItemBottomLineColor(i16);
        }
    }

    public int getCols() {
        return this.f13023d;
    }

    public int getItemBottomLineColor() {
        return this.f13009M;
    }

    public int getItemBottomLineHeight() {
        return this.f13006J;
    }

    public int getItemBottomLineMarginLeft() {
        return this.f13007K;
    }

    public int getItemBottomLineMarginRight() {
        return this.f13008L;
    }

    public int getItemHeight() {
        return this.f12997A;
    }

    public int getItemNormalBg() {
        return this.f13001E;
    }

    public int getItemNormalDrawable() {
        return this.f13003G;
    }

    public int getItemPaddingLeft() {
        return this.f13044y;
    }

    public int getItemPaddingRight() {
        return this.f13045z;
    }

    public int getItemSelectedBg() {
        return this.f13002F;
    }

    public int getItemSelectedDrawable() {
        return this.f13004H;
    }

    public int getItemTextGravity() {
        return this.f13005I;
    }

    public int getItemTextNormalColor() {
        return this.f12999C;
    }

    public int getItemTextSelectedColor() {
        return this.f13000D;
    }

    public int getItemTextSize() {
        return this.f12998B;
    }

    public int getListMaxHeight() {
        return this.f13043x;
    }

    public int getMaskBg() {
        return this.f13042w;
    }

    public int getSplitLineColor() {
        return this.f13039t;
    }

    public int getSplitLineHeight() {
        return this.f13041v;
    }

    public int getSplitLineWidth() {
        return this.f13040u;
    }

    public int getTopBg() {
        return this.f13026g;
    }

    public int getTopBottomLineColor() {
        return this.f13038s;
    }

    public int getTopBottomLineHeight() {
        return this.f13037r;
    }

    public int getTopBottomLineWidth() {
        return this.f13036q;
    }

    public String getTopBtnTextPrefix() {
        return this.f13024e;
    }

    public String getTopBtnTextSuffix() {
        return this.f13025f;
    }

    public int getTopHeight() {
        return this.f13027h;
    }

    public int getTopNormalDrawableResId() {
        return this.f13035p;
    }

    public int getTopSelectedDrawableResId() {
        return this.f13034o;
    }

    public int getTopSplitLineColor() {
        return this.f13028i;
    }

    public int getTopSplitLineHeight() {
        return this.f13030k;
    }

    public int getTopSplitLineWidth() {
        return this.f13029j;
    }

    public int getTopTextNormalColor() {
        return this.f13032m;
    }

    public int getTopTextSelectedColor() {
        return this.f13033n;
    }

    public int getTopTextSize() {
        return this.f13031l;
    }

    public void setAnimationEnabled(boolean z) {
        this.f13021b = z;
    }

    public void setCols(int i) {
        this.f13023d = i;
    }

    public void setItemBottomLineColor(int i) {
        this.f13009M = i;
    }

    public void setItemBottomLineHeight(int i) {
        this.f13006J = i;
    }

    public void setItemBottomLineMarginLeft(int i) {
        this.f13007K = i;
    }

    public void setItemBottomLineMarginRight(int i) {
        this.f13008L = i;
    }

    public void setItemHeight(int i) {
        this.f12997A = i;
    }

    public void setItemNormalBg(int i) {
        this.f13001E = i;
    }

    public void setItemNormalDrawable(int i) {
        this.f13003G = i;
    }

    public void setItemPaddingLeft(int i) {
        this.f13044y = i;
    }

    public void setItemPaddingRight(int i) {
        this.f13045z = i;
    }

    public void setItemSelectedBg(int i) {
        this.f13002F = i;
    }

    public void setItemSelectedDrawable(int i) {
        this.f13004H = i;
    }

    public void setItemTextGravity(int i) {
        this.f13005I = i;
    }

    public void setItemTextNormalColor(int i) {
        this.f12999C = i;
    }

    public void setItemTextSelectedColor(int i) {
        this.f13000D = i;
    }

    public void setItemTextSize(int i) {
        this.f12998B = i;
    }

    public void setListMaxHeight(int i) {
        this.f13043x = i;
    }

    public void setMaskBg(int i) {
        this.f13042w = i;
    }

    public void setOnDropdownListListener(OnDropdownListListener onDropdownListListener) {
        this.f13019W = onDropdownListListener;
    }

    public void setOnlyShowOne(boolean z) {
        this.f13022c = z;
    }

    public void setSplitLineColor(int i) {
        this.f13039t = i;
    }

    public void setSplitLineHeight(int i) {
        this.f13041v = i;
    }

    public void setSplitLineWidth(int i) {
        this.f13040u = i;
    }

    public void setTopBg(int i) {
        this.f13026g = i;
    }

    public void setTopBottomLineColor(int i) {
        this.f13038s = i;
    }

    public void setTopBottomLineHeight(int i) {
        this.f13037r = i;
    }

    public void setTopBottomLineWidth(int i) {
        this.f13036q = i;
    }

    public void setTopBtnTextPrefix(String str) {
        this.f13024e = str;
    }

    public void setTopBtnTextSuffix(String str) {
        this.f13025f = str;
    }

    public void setTopHeight(int i) {
        this.f13027h = i;
    }

    public void setTopNormalDrawableResId(int i) {
        this.f13035p = i;
    }

    public void setTopSelectedDrawableResId(int i) {
        this.f13034o = i;
    }

    public void setTopSplitLineColor(int i) {
        this.f13028i = i;
    }

    public void setTopSplitLineHeight(int i) {
        this.f13030k = i;
    }

    public void setTopSplitLineWidth(int i) {
        this.f13029j = i;
    }

    public void setTopTextNormalColor(int i) {
        this.f13032m = i;
    }

    public void setTopTextSelectedColor(int i) {
        this.f13033n = i;
    }

    public void setTopTextSize(int i) {
        this.f13031l = i;
    }

    /* renamed from: a */
    public final void m31460a(View view) {
        this.f13017U.hide();
    }

    public DropdownLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13021b = true;
        this.f13022c = false;
        this.f13023d = 1;
        this.f13024e = null;
        this.f13025f = null;
        this.f13026g = -1;
        this.f13027h = (int) TypedValue.applyDimension(1, 48.0f, getResources().getDisplayMetrics());
        this.f13028i = -3355444;
        this.f13029j = (int) TypedValue.applyDimension(1, 0.5f, getResources().getDisplayMetrics());
        this.f13030k = (int) TypedValue.applyDimension(1, 18.0f, getResources().getDisplayMetrics());
        this.f13031l = -1;
        this.f13032m = -1;
        this.f13033n = -1;
        this.f13034o = -1;
        this.f13035p = -1;
        this.f13036q = -1;
        this.f13037r = -1;
        this.f13038s = -1;
        this.f13039t = -3355444;
        this.f13040u = -1;
        this.f13041v = (int) TypedValue.applyDimension(1, 0.5f, getResources().getDisplayMetrics());
        this.f13042w = Color.parseColor("#80000000");
        this.f13043x = -1;
        this.f13044y = -1;
        this.f13045z = -1;
        this.f12997A = -1;
        this.f12998B = -1;
        this.f12999C = -1;
        this.f13000D = -1;
        this.f13001E = -1;
        this.f13002F = -1;
        this.f13003G = -1;
        this.f13004H = -1;
        this.f13005I = -1;
        this.f13006J = -1;
        this.f13007K = -1;
        this.f13008L = -1;
        this.f13009M = -1;
        this.f13011O = new ArrayList();
        this.f13012P = new ArrayList();
        this.f13013Q = new ArrayList();
        this.f13017U = new DropdownButtonsController();
        this.f13018V = 0;
        this.f13020a = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5413R.styleable.DropdownLayout);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == 18) {
                this.f13022c = obtainStyledAttributes.getBoolean(index, false);
            } else if (index == 0) {
                this.f13023d = obtainStyledAttributes.getInt(index, 1);
            } else if (index == 29) {
                this.f13024e = obtainStyledAttributes.getString(index);
            } else if (index == 32) {
                this.f13025f = obtainStyledAttributes.getString(index);
            } else if (index == 22) {
                this.f13026g = obtainStyledAttributes.getColor(index, -1);
            } else if (index == 33) {
                this.f13027h = (int) obtainStyledAttributes.getDimension(index, TypedValue.applyDimension(1, index, getResources().getDisplayMetrics()));
            } else if (index == 34) {
                this.f13028i = obtainStyledAttributes.getColor(index, -3355444);
            } else if (index == 36) {
                this.f13029j = (int) obtainStyledAttributes.getDimension(index, TypedValue.applyDimension(1, index, getResources().getDisplayMetrics()));
            } else if (index == 35) {
                this.f13030k = (int) obtainStyledAttributes.getDimension(index, TypedValue.applyDimension(1, index, getResources().getDisplayMetrics()));
            } else if (index == 31) {
                this.f13031l = (int) obtainStyledAttributes.getDimension(index, TypedValue.applyDimension(2, index, getResources().getDisplayMetrics()));
            } else if (index == 28) {
                this.f13032m = obtainStyledAttributes.getColor(index, WebView.NIGHT_MODE_COLOR);
            } else if (index == 30) {
                this.f13033n = obtainStyledAttributes.getColor(index, WebView.NIGHT_MODE_COLOR);
            } else if (index == 26) {
                this.f13035p = obtainStyledAttributes.getResourceId(index, -1);
            } else if (index == 27) {
                this.f13034o = obtainStyledAttributes.getResourceId(index, -1);
            } else if (index == 23) {
                this.f13038s = obtainStyledAttributes.getColor(index, -3355444);
            } else if (index == 25) {
                this.f13036q = (int) obtainStyledAttributes.getDimension(index, TypedValue.applyDimension(1, index, getResources().getDisplayMetrics()));
            } else if (index == 24) {
                this.f13037r = (int) obtainStyledAttributes.getDimension(index, TypedValue.applyDimension(1, index, getResources().getDisplayMetrics()));
            } else if (index == 19) {
                this.f13039t = obtainStyledAttributes.getColor(index, -3355444);
            } else if (index == 21) {
                this.f13040u = (int) obtainStyledAttributes.getDimension(index, TypedValue.applyDimension(1, index, getResources().getDisplayMetrics()));
            } else if (index == 20) {
                this.f13041v = (int) obtainStyledAttributes.getDimension(index, TypedValue.applyDimension(1, index, getResources().getDisplayMetrics()));
            } else if (index == 17) {
                this.f13042w = obtainStyledAttributes.getColor(index, -7829368);
            } else if (index == 16) {
                this.f13043x = (int) obtainStyledAttributes.getDimension(index, TypedValue.applyDimension(1, index, getResources().getDisplayMetrics()));
            } else if (index == 8) {
                this.f13044y = (int) obtainStyledAttributes.getDimension(index, TypedValue.applyDimension(1, index, getResources().getDisplayMetrics()));
            } else if (index == 9) {
                this.f13045z = (int) obtainStyledAttributes.getDimension(index, TypedValue.applyDimension(1, index, getResources().getDisplayMetrics()));
            } else if (index == 5) {
                this.f12997A = (int) obtainStyledAttributes.getDimension(index, TypedValue.applyDimension(1, index, getResources().getDisplayMetrics()));
            } else if (index == 15) {
                this.f12998B = (int) obtainStyledAttributes.getDimension(index, TypedValue.applyDimension(2, index, getResources().getDisplayMetrics()));
            } else if (index == 13) {
                this.f12999C = obtainStyledAttributes.getColor(index, WebView.NIGHT_MODE_COLOR);
            } else if (index == 14) {
                this.f13000D = obtainStyledAttributes.getColor(index, WebView.NIGHT_MODE_COLOR);
            } else if (index == 6) {
                this.f13001E = obtainStyledAttributes.getColor(index, -1);
            } else if (index == 11) {
                this.f13002F = obtainStyledAttributes.getColor(index, -7829368);
            } else if (index == 7) {
                this.f13003G = obtainStyledAttributes.getResourceId(index, -1);
            } else if (index == 10) {
                this.f13004H = obtainStyledAttributes.getResourceId(index, -1);
            } else if (index == 12) {
                this.f13005I = obtainStyledAttributes.getInt(index, -1);
            } else if (index == 2) {
                this.f13006J = (int) obtainStyledAttributes.getDimension(index, TypedValue.applyDimension(1, index, getResources().getDisplayMetrics()));
            } else if (index == 3) {
                this.f13007K = (int) obtainStyledAttributes.getDimension(index, TypedValue.applyDimension(1, index, getResources().getDisplayMetrics()));
            } else if (index == 4) {
                this.f13008L = (int) obtainStyledAttributes.getDimension(index, TypedValue.applyDimension(1, index, getResources().getDisplayMetrics()));
            } else if (index == 1) {
                this.f13009M = obtainStyledAttributes.getColor(index, -7829368);
            }
        }
    }
}
