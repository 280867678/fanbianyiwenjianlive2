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
import com.zhy.view.flowlayout.C6822b;
import com.zhy.view.flowlayout.TagAdapter;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes2.dex */
public class TagFlowLayout extends FlowLayout implements TagAdapter.AbstractC6824a {

    /* renamed from: d */
    private TagAdapter f26195d;

    /* renamed from: e */
    private int f26196e;

    /* renamed from: f */
    private Set<Integer> f26197f;

    /* renamed from: g */
    private AbstractC6820a f26198g;

    /* renamed from: h */
    private AbstractC6821b f26199h;

    /* renamed from: com.zhy.view.flowlayout.TagFlowLayout$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6820a {
        /* renamed from: a */
        void m334a(Set<Integer> set);
    }

    /* renamed from: com.zhy.view.flowlayout.TagFlowLayout$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6821b {
        /* renamed from: a */
        boolean m333a(View view, int i, FlowLayout aVar);
    }

    public TagFlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f26196e = -1;
        this.f26197f = new HashSet();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6822b.C6823a.TagFlowLayout);
        this.f26196e = obtainStyledAttributes.getInt(C6822b.C6823a.TagFlowLayout_max_select, -1);
        obtainStyledAttributes.recycle();
    }

    public TagFlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.zhy.view.flowlayout.FlowLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            TagView dVar = (TagView) getChildAt(i3);
            if (dVar.getVisibility() != 8 && dVar.getTagView().getVisibility() == 8) {
                dVar.setVisibility(8);
            }
        }
        super.onMeasure(i, i2);
    }

    public void setOnSelectListener(AbstractC6820a aVar) {
        this.f26198g = aVar;
    }

    public void setOnTagClickListener(AbstractC6821b bVar) {
        this.f26199h = bVar;
    }

    public void setAdapter(TagAdapter cVar) {
        this.f26195d = cVar;
        this.f26195d.m327a(this);
        this.f26197f.clear();
        m341a();
    }

    /* renamed from: a */
    private void m341a() {
        removeAllViews();
        TagAdapter cVar = this.f26195d;
        HashSet<Integer> a = cVar.m332a();
        for (final int i = 0; i < cVar.m326b(); i++) {
            View a2 = cVar.mo328a(this, i, cVar.m331a(i));
            final TagView dVar = new TagView(getContext());
            a2.setDuplicateParentStateEnabled(true);
            if (a2.getLayoutParams() != null) {
                dVar.setLayoutParams(a2.getLayoutParams());
            } else {
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                marginLayoutParams.setMargins(m339a(getContext(), 5.0f), m339a(getContext(), 5.0f), m339a(getContext(), 5.0f), m339a(getContext(), 5.0f));
                dVar.setLayoutParams(marginLayoutParams);
            }
            a2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            dVar.addView(a2);
            addView(dVar);
            if (a.contains(Integer.valueOf(i))) {
                m340a(i, dVar);
            }
            if (this.f26195d.m329a(i, (int) cVar.m331a(i))) {
                m340a(i, dVar);
            }
            a2.setClickable(false);
            dVar.setOnClickListener(new View.OnClickListener() { // from class: com.zhy.view.flowlayout.TagFlowLayout.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TagFlowLayout.this.m336a(dVar, i);
                    if (TagFlowLayout.this.f26199h != null) {
                        TagFlowLayout.this.f26199h.m333a(dVar, i, TagFlowLayout.this);
                    }
                }
            });
        }
        this.f26197f.addAll(a);
    }

    public void setMaxSelectCount(int i) {
        if (this.f26197f.size() > i) {
            Log.w("TagFlowLayout", "you has already select more than " + i + " views , so it will be clear .");
            this.f26197f.clear();
        }
        this.f26196e = i;
    }

    public Set<Integer> getSelectedList() {
        return new HashSet(this.f26197f);
    }

    /* renamed from: a */
    private void m340a(int i, TagView dVar) {
        dVar.setChecked(true);
        this.f26195d.m330a(i, dVar.getTagView());
    }

    /* renamed from: b */
    private void m335b(int i, TagView dVar) {
        dVar.setChecked(false);
        this.f26195d.m325b(i, dVar.getTagView());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m336a(TagView dVar, int i) {
        if (dVar.isChecked()) {
            m335b(i, dVar);
            this.f26197f.remove(Integer.valueOf(i));
        } else if (this.f26196e == 1 && this.f26197f.size() == 1) {
            Integer next = this.f26197f.iterator().next();
            m335b(next.intValue(), (TagView) getChildAt(next.intValue()));
            m340a(i, dVar);
            this.f26197f.remove(next);
            this.f26197f.add(Integer.valueOf(i));
        } else if (this.f26196e <= 0 || this.f26197f.size() < this.f26196e) {
            m340a(i, dVar);
            this.f26197f.add(Integer.valueOf(i));
        } else {
            return;
        }
        AbstractC6820a aVar = this.f26198g;
        if (aVar != null) {
            aVar.m334a(new HashSet(this.f26197f));
        }
    }

    public TagAdapter getAdapter() {
        return this.f26195d;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_default", super.onSaveInstanceState());
        String str = "";
        if (this.f26197f.size() > 0) {
            for (Integer num : this.f26197f) {
                str = str + num.intValue() + "|";
            }
            str = str.substring(0, str.length() - 1);
        }
        bundle.putString("key_choose_pos", str);
        return bundle;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            String string = bundle.getString("key_choose_pos");
            if (!TextUtils.isEmpty(string)) {
                for (String str : string.split("\\|")) {
                    int parseInt = Integer.parseInt(str);
                    this.f26197f.add(Integer.valueOf(parseInt));
                    TagView dVar = (TagView) getChildAt(parseInt);
                    if (dVar != null) {
                        m340a(parseInt, dVar);
                    }
                }
            }
            super.onRestoreInstanceState(bundle.getParcelable("key_default"));
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    /* renamed from: a */
    public static int m339a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
