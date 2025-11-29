package com.fanchen.imovie.view.dropdown;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.aiyouni.sdd67.R;
import java.util.List;

/* loaded from: classes.dex */
public class DropdownListView extends ScrollView {

    /* renamed from: a */
    public Context f13055a;

    /* renamed from: b */
    public LinearLayout f13056b;

    /* renamed from: c */
    public DropdownItemObject f13057c;

    /* renamed from: d */
    public List<? extends DropdownItemObject> f13058d;

    /* renamed from: e */
    public DropdownButton f13059e;

    /* renamed from: f */
    public boolean f13060f;

    /* renamed from: g */
    public String f13061g;

    /* renamed from: h */
    public String f13062h;

    /* renamed from: i */
    public int f13063i;

    /* renamed from: j */
    public int f13064j;

    /* renamed from: k */
    public int f13065k;

    /* renamed from: l */
    public int f13066l;

    /* renamed from: m */
    public int f13067m;

    /* renamed from: n */
    public int f13068n;

    /* renamed from: o */
    public int f13069o;

    /* renamed from: p */
    public int f13070p;

    /* renamed from: q */
    public int f13071q;

    /* renamed from: r */
    public int f13072r;

    /* renamed from: s */
    public int f13073s;

    /* renamed from: t */
    public int f13074t;

    /* renamed from: u */
    public int f13075u;

    /* renamed from: v */
    public int f13076v;

    /* renamed from: w */
    public int f13077w;

    /* renamed from: x */
    public int f13078x;

    /* renamed from: com.fanchen.imovie.view.dropdown.DropdownListView$1 */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC29391 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Container f13079a;
        public final /* synthetic */ DropdownListView this$0;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DropdownItemObject dropdownItemObject = (DropdownItemObject) view.getTag();
            if (dropdownItemObject != null) {
                DropdownListView dropdownListView = this.this$0;
                DropdownItemObject dropdownItemObject2 = dropdownListView.f13057c;
                dropdownListView.f13057c = dropdownItemObject;
                dropdownListView.m31444a();
                this.f13079a.hide();
                DropdownListView dropdownListView2 = this.this$0;
                if (dropdownItemObject2 != dropdownListView2.f13057c) {
                    this.f13079a.mo31442a(dropdownListView2);
                }
            }
        }
    }

    /* renamed from: com.fanchen.imovie.view.dropdown.DropdownListView$2 */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC29402 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Container f13080a;
        public final /* synthetic */ DropdownListView this$0;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.this$0.getVisibility() == 0) {
                this.f13080a.hide();
            } else {
                this.f13080a.mo31441b(this.this$0);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface Container {
        /* renamed from: a */
        void mo31442a(DropdownListView dropdownListView);

        /* renamed from: b */
        void mo31441b(DropdownListView dropdownListView);

        void hide();
    }

    public DropdownListView(Context context) {
        this(context, null);
    }

    private void setDropdownListItemViewStyle(DropdownListItemView dropdownListItemView) {
        int i = this.f13071q;
        if (i != -1) {
            dropdownListItemView.setItemTextSize(i);
        }
        int i2 = this.f13072r;
        if (i2 != -1) {
            dropdownListItemView.setItemTextNormalColor(i2);
        }
        int i3 = this.f13073s;
        if (i3 != -1) {
            dropdownListItemView.setItemTextSelectedColor(i3);
        }
        int i4 = this.f13074t;
        if (i4 != -1) {
            dropdownListItemView.setItemNormalBg(i4);
        }
        int i5 = this.f13075u;
        if (i5 != -1) {
            dropdownListItemView.setItemSelectedBg(i5);
        }
        int i6 = this.f13076v;
        if (i6 != -1) {
            dropdownListItemView.setItemNormalDrawableResId(i6);
        }
        int i7 = this.f13077w;
        if (i7 != -1) {
            dropdownListItemView.setItemSelectedDrawableResId(i7);
        }
        int i8 = this.f13078x;
        if (i8 != -1) {
            dropdownListItemView.setItemTextGravity(i8);
        }
    }

    /* renamed from: a */
    public void m31444a() {
        int childCount = this.f13056b.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.f13056b.getChildAt(i);
            if (childAt instanceof DropdownListItemView) {
                DropdownListItemView dropdownListItemView = (DropdownListItemView) childAt;
                setDropdownListItemViewStyle(dropdownListItemView);
                DropdownItemObject dropdownItemObject = (DropdownItemObject) dropdownListItemView.getTag();
                if (dropdownItemObject != null) {
                    boolean z = dropdownItemObject == this.f13057c;
                    String a = dropdownItemObject.m31461a();
                    dropdownListItemView.m31445a(TextUtils.isEmpty(a) ? dropdownItemObject.f12994b : dropdownItemObject.f12994b + a, z);
                    if (z) {
                        if (this.f13060f) {
                            dropdownListItemView.setVisibility(8);
                        }
                        String str = dropdownItemObject.f12994b;
                        if (!TextUtils.isEmpty(this.f13061g)) {
                            str = this.f13061g + str;
                        }
                        if (!TextUtils.isEmpty(this.f13062h)) {
                            str = str + this.f13062h;
                        }
                        this.f13059e.setText(str);
                    } else {
                        dropdownListItemView.setVisibility(0);
                    }
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: b */
    public final void m31443b() {
        this.f13056b = (LinearLayout) LayoutInflater.from(getContext()).inflate(R.layout.tab_dropdown_list, (ViewGroup) this, true).findViewById(R.id.linearLayout);
    }

    public int getCurrentSelectedId() {
        DropdownItemObject dropdownItemObject;
        List<? extends DropdownItemObject> list = this.f13058d;
        if (list == null || (dropdownItemObject = this.f13057c) == null) {
            return 0;
        }
        return list.indexOf(dropdownItemObject);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        if (this.f13063i != -1) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (mode == 1073741824 && size > (i5 = this.f13063i)) {
                size = i5;
            }
            if (mode == 0 && size > (i4 = this.f13063i)) {
                size = i4;
            }
            if (mode == Integer.MIN_VALUE && size > (i3 = this.f13063i)) {
                size = i3;
            }
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, mode));
            return;
        }
        super.onMeasure(i, i2);
    }

    public void setItemBottomLineColor(int i) {
        this.f13070p = i;
    }

    public void setItemBottomLineHeight(int i) {
        this.f13067m = i;
    }

    public void setItemBottomLineMarginLeft(int i) {
        this.f13068n = i;
    }

    public void setItemBottomLineMarginRight(int i) {
        this.f13069o = i;
    }

    public void setItemHeight(int i) {
        this.f13066l = i;
    }

    public void setItemNormalBg(int i) {
        this.f13074t = i;
    }

    public void setItemNormalDrawableResId(int i) {
        this.f13076v = i;
    }

    public void setItemPaddingLeft(int i) {
        this.f13064j = i;
    }

    public void setItemPaddingRight(int i) {
        this.f13065k = i;
    }

    public void setItemSelectedBg(int i) {
        this.f13075u = i;
    }

    public void setItemSelectedDrawableResId(int i) {
        this.f13077w = i;
    }

    public void setItemTextGravity(int i) {
        this.f13078x = i;
    }

    public void setItemTextNormalColor(int i) {
        this.f13072r = i;
    }

    public void setItemTextSelectedColor(int i) {
        this.f13073s = i;
    }

    public void setItemTextSize(int i) {
        this.f13071q = i;
    }

    public void setListMaxHeight(int i) {
        this.f13063i = i;
    }

    public void setOnlyShowOne(boolean z) {
        this.f13060f = z;
    }

    public void setTopBtnTextPrefix(String str) {
        this.f13061g = str;
    }

    public void setTopBtnTextSuffix(String str) {
        this.f13062h = str;
    }

    public DropdownListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DropdownListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13060f = false;
        this.f13061g = null;
        this.f13062h = null;
        this.f13063i = -1;
        this.f13064j = (int) TypedValue.applyDimension(1, 3.0f, getResources().getDisplayMetrics());
        this.f13065k = (int) TypedValue.applyDimension(1, 3.0f, getResources().getDisplayMetrics());
        this.f13066l = (int) TypedValue.applyDimension(1, 48.0f, getResources().getDisplayMetrics());
        this.f13067m = (int) TypedValue.applyDimension(1, 1.0f, getResources().getDisplayMetrics());
        this.f13068n = 0;
        this.f13069o = 0;
        this.f13070p = Color.parseColor("#ffe4e4e4");
        this.f13071q = -1;
        this.f13072r = -1;
        this.f13073s = -1;
        this.f13074t = -1;
        this.f13075u = -1;
        this.f13076v = -1;
        this.f13077w = -1;
        this.f13078x = -1;
        this.f13055a = context;
        m31443b();
    }
}
