package com.zhy.view.flowlayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.zhy.view.flowlayout.AbstractC17453b;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes5.dex */
public class TagFlowLayout extends FlowLayout implements AbstractC17453b.AbstractC17454a {

    /* renamed from: g */
    private static final String f55564g = "TagFlowLayout";

    /* renamed from: j */
    private static final String f55565j = "key_choose_pos";

    /* renamed from: k */
    private static final String f55566k = "key_default";

    /* renamed from: d */
    public Set<Integer> f55567d;

    /* renamed from: e */
    private AbstractC17453b f55568e;

    /* renamed from: f */
    private int f55569f;

    /* renamed from: h */
    private AbstractC17450a f55570h;

    /* renamed from: i */
    private AbstractC17451b f55571i;

    /* renamed from: com.zhy.view.flowlayout.TagFlowLayout$a */
    /* loaded from: classes5.dex */
    public interface AbstractC17450a {
        /* renamed from: a */
        void mo18237a(Set<Integer> set);
    }

    /* renamed from: com.zhy.view.flowlayout.TagFlowLayout$b */
    /* loaded from: classes5.dex */
    public interface AbstractC17451b {
        /* renamed from: a */
        boolean mo18236a(View view, int i, FlowLayout flowLayout);
    }

    public TagFlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f55567d = new HashSet();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C17445R.styleable.TagFlowLayout);
        this.f55569f = obtainStyledAttributes.getInt(C17445R.styleable.TagFlowLayout_max_select, -1);
        obtainStyledAttributes.recycle();
    }

    public TagFlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TagFlowLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.zhy.view.flowlayout.FlowLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            TagView tagView = (TagView) getChildAt(i3);
            if (tagView.getVisibility() != 8 && tagView.getTagView().getVisibility() == 8) {
                tagView.setVisibility(8);
            }
        }
        super.onMeasure(i, i2);
    }

    public void setOnSelectListener(AbstractC17450a aVar) {
        this.f55570h = aVar;
    }

    public void setOnTagClickListener(AbstractC17451b bVar) {
        this.f55571i = bVar;
    }

    public void setAdapter(AbstractC17453b bVar) {
        this.f55568e = bVar;
        this.f55568e.setOnDataChangedListener(this);
        this.f55567d.clear();
        m18239b();
    }

    /* renamed from: b */
    private void m18239b() {
        removeAllViews();
        AbstractC17453b bVar = this.f55568e;
        HashSet<Integer> a = bVar.m18235a();
        for (final int i = 0; i < bVar.m18228b(); i++) {
            View a2 = bVar.mo18231a(this, i, bVar.m18234a(i));
            final TagView tagView = new TagView(getContext());
            a2.setDuplicateParentStateEnabled(true);
            if (a2.getLayoutParams() != null) {
                tagView.setLayoutParams(a2.getLayoutParams());
            } else {
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                marginLayoutParams.setMargins(m18243a(getContext(), 5.0f), m18243a(getContext(), 5.0f), m18243a(getContext(), 5.0f), m18243a(getContext(), 5.0f));
                tagView.setLayoutParams(marginLayoutParams);
            }
            a2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            tagView.addView(a2);
            addView(tagView);
            if (a.contains(Integer.valueOf(i))) {
                m18244a(i, tagView);
            }
            if (this.f55568e.m18232a(i, (int) bVar.m18234a(i))) {
                m18244a(i, tagView);
            }
            a2.setClickable(false);
            tagView.setOnClickListener(new View.OnClickListener() { // from class: com.zhy.view.flowlayout.TagFlowLayout.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TagFlowLayout.this.m18240a(tagView, i);
                    if (TagFlowLayout.this.f55571i != null) {
                        TagFlowLayout.this.f55571i.mo18236a(tagView, i, TagFlowLayout.this);
                    }
                }
            });
        }
        this.f55567d.addAll(a);
    }

    public void setMaxSelectCount(int i) {
        if (this.f55567d.size() > i) {
            Log.w(f55564g, "you has already select more than " + i + " views , so it will be clear .");
            this.f55567d.clear();
        }
        this.f55569f = i;
    }

    public Set<Integer> getSelectedList() {
        return new HashSet(this.f55567d);
    }

    /* renamed from: a */
    private void m18244a(int i, TagView tagView) {
        tagView.setChecked(true);
        this.f55568e.mo18233a(i, tagView.getTagView());
    }

    /* renamed from: b */
    private void m18238b(int i, TagView tagView) {
        tagView.setChecked(false);
        this.f55568e.mo18227b(i, tagView.getTagView());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m18240a(TagView tagView, int i) {
        if (tagView.isChecked()) {
            m18238b(i, tagView);
            this.f55567d.remove(Integer.valueOf(i));
        } else if (this.f55569f == 1 && this.f55567d.size() == 1) {
            Integer next = this.f55567d.iterator().next();
            m18238b(next.intValue(), (TagView) getChildAt(next.intValue()));
            m18244a(i, tagView);
            this.f55567d.remove(next);
            this.f55567d.add(Integer.valueOf(i));
        } else if (this.f55569f <= 0 || this.f55567d.size() < this.f55569f) {
            m18244a(i, tagView);
            this.f55567d.add(Integer.valueOf(i));
        } else {
            return;
        }
        AbstractC17450a aVar = this.f55570h;
        if (aVar != null) {
            aVar.mo18237a(new HashSet(this.f55567d));
        }
    }

    public AbstractC17453b getAdapter() {
        return this.f55568e;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable(f55566k, super.onSaveInstanceState());
        StringBuilder sb = new StringBuilder();
        if (this.f55567d.size() > 0) {
            for (Integer num : this.f55567d) {
                sb.append(num.intValue());
                sb.append("|");
            }
            sb = new StringBuilder(sb.substring(0, sb.length() - 1));
        }
        bundle.putString(f55565j, sb.toString());
        return bundle;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            String string = bundle.getString(f55565j);
            if (!TextUtils.isEmpty(string)) {
                for (String str : string.split("\\|")) {
                    int parseInt = Integer.parseInt(str);
                    this.f55567d.add(Integer.valueOf(parseInt));
                    TagView tagView = (TagView) getChildAt(parseInt);
                    if (tagView != null) {
                        m18244a(parseInt, tagView);
                    }
                }
            }
            super.onRestoreInstanceState(bundle.getParcelable(f55566k));
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // com.zhy.view.flowlayout.AbstractC17453b.AbstractC17454a
    /* renamed from: a */
    public void mo18224a() {
        this.f55567d.clear();
        m18239b();
    }

    /* renamed from: a */
    public static int m18243a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
