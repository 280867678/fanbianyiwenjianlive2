package com.one.cucumber.widget;

import android.content.Context;
import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.WrapperListAdapter;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class HeaderGridView extends GridView {

    /* renamed from: a */
    private static final String f37333a = "HeaderGridView";

    /* renamed from: b */
    private ArrayList<C10935a> f37334b = new ArrayList<>();

    @Override // android.view.ViewGroup
    public void setClipChildren(boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.widget.HeaderGridView$a */
    /* loaded from: classes4.dex */
    public static class C10935a {

        /* renamed from: a */
        public View f37336a;

        /* renamed from: b */
        public ViewGroup f37337b;

        /* renamed from: c */
        public Object f37338c;

        /* renamed from: d */
        public boolean f37339d;

        private C10935a() {
        }
    }

    /* renamed from: a */
    private void m35327a() {
        super.setClipChildren(false);
    }

    public HeaderGridView(Context context) {
        super(context);
        m35327a();
    }

    public HeaderGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m35327a();
    }

    public HeaderGridView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m35327a();
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ListAdapter adapter = getAdapter();
        if (adapter != null && (adapter instanceof C10936b)) {
            ((C10936b) adapter).m35321a(getNumColumns());
        }
    }

    /* renamed from: a */
    public void m35325a(View view, Object obj, boolean z) {
        ListAdapter adapter = getAdapter();
        if (adapter == null || (adapter instanceof C10936b)) {
            C10935a aVar = new C10935a();
            FullWidthFixedViewLayout fullWidthFixedViewLayout = new FullWidthFixedViewLayout(getContext());
            fullWidthFixedViewLayout.addView(view);
            aVar.f37336a = view;
            aVar.f37337b = fullWidthFixedViewLayout;
            aVar.f37338c = obj;
            aVar.f37339d = z;
            this.f37334b.add(aVar);
            if (adapter != null) {
                ((C10936b) adapter).m35318b();
                return;
            }
            return;
        }
        throw new IllegalStateException("Cannot add header view to grid -- setAdapter has already been called.");
    }

    /* renamed from: a */
    public void m35326a(View view) {
        m35325a(view, null, true);
    }

    public int getHeaderViewCount() {
        return this.f37334b.size();
    }

    /* renamed from: b */
    public boolean m35323b(View view) {
        boolean z = false;
        if (this.f37334b.size() > 0) {
            ListAdapter adapter = getAdapter();
            if (adapter != null && ((C10936b) adapter).m35320a(view)) {
                z = true;
            }
            m35324a(view, this.f37334b);
        }
        return z;
    }

    /* renamed from: a */
    private void m35324a(View view, ArrayList<C10935a> arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (arrayList.get(i).f37336a == view) {
                arrayList.remove(i);
                return;
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView
    public void setAdapter(ListAdapter listAdapter) {
        if (this.f37334b.size() > 0) {
            C10936b bVar = new C10936b(this.f37334b, listAdapter);
            int numColumns = getNumColumns();
            if (numColumns > 1) {
                bVar.m35321a(numColumns);
            }
            super.setAdapter((ListAdapter) bVar);
            return;
        }
        super.setAdapter(listAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public class FullWidthFixedViewLayout extends FrameLayout {
        public FullWidthFixedViewLayout(Context context) {
            super(context);
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((HeaderGridView.this.getMeasuredWidth() - HeaderGridView.this.getPaddingLeft()) - HeaderGridView.this.getPaddingRight(), View.MeasureSpec.getMode(i)), i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.widget.HeaderGridView$b */
    /* loaded from: classes4.dex */
    public static class C10936b implements Filterable, WrapperListAdapter {

        /* renamed from: a */
        ArrayList<C10935a> f37340a;

        /* renamed from: b */
        boolean f37341b;

        /* renamed from: d */
        private final ListAdapter f37343d;

        /* renamed from: f */
        private final boolean f37345f;

        /* renamed from: c */
        private final DataSetObservable f37342c = new DataSetObservable();

        /* renamed from: e */
        private int f37344e = 1;

        public C10936b(ArrayList<C10935a> arrayList, ListAdapter listAdapter) {
            this.f37343d = listAdapter;
            this.f37345f = listAdapter instanceof Filterable;
            if (arrayList != null) {
                this.f37340a = arrayList;
                this.f37341b = m35319a(this.f37340a);
                return;
            }
            throw new IllegalArgumentException("headerViewInfos cannot be null");
        }

        /* renamed from: a */
        public int m35322a() {
            return this.f37340a.size();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            ListAdapter listAdapter = this.f37343d;
            return (listAdapter == null || listAdapter.isEmpty()) && m35322a() == 0;
        }

        /* renamed from: a */
        public void m35321a(int i) {
            if (i < 1) {
                throw new IllegalArgumentException("Number of columns must be 1 or more");
            } else if (this.f37344e != i) {
                this.f37344e = i;
                m35318b();
            }
        }

        /* renamed from: a */
        private boolean m35319a(ArrayList<C10935a> arrayList) {
            if (arrayList == null) {
                return true;
            }
            Iterator<C10935a> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (!it2.next().f37339d) {
                    return false;
                }
            }
            return true;
        }

        /* renamed from: a */
        public boolean m35320a(View view) {
            for (int i = 0; i < this.f37340a.size(); i++) {
                if (this.f37340a.get(i).f37336a == view) {
                    this.f37340a.remove(i);
                    this.f37341b = m35319a(this.f37340a);
                    this.f37342c.notifyChanged();
                    return true;
                }
            }
            return false;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            if (this.f37343d != null) {
                return (m35322a() * this.f37344e) + this.f37343d.getCount();
            }
            return m35322a() * this.f37344e;
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f37343d;
            if (listAdapter != null) {
                return this.f37341b && listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i) {
            int a = m35322a();
            int i2 = this.f37344e;
            int i3 = a * i2;
            if (i < i3) {
                return i % i2 == 0 && this.f37340a.get(i / i2).f37339d;
            }
            int i4 = i - i3;
            ListAdapter listAdapter = this.f37343d;
            if (listAdapter != null && i4 < listAdapter.getCount()) {
                return this.f37343d.isEnabled(i4);
            }
            throw new ArrayIndexOutOfBoundsException(i);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            int a = m35322a();
            int i2 = this.f37344e;
            int i3 = a * i2;
            if (i >= i3) {
                int i4 = i - i3;
                ListAdapter listAdapter = this.f37343d;
                if (listAdapter != null && i4 < listAdapter.getCount()) {
                    return this.f37343d.getItem(i4);
                }
                throw new ArrayIndexOutOfBoundsException(i);
            } else if (i % i2 == 0) {
                return this.f37340a.get(i / i2).f37338c;
            } else {
                return null;
            }
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            int i2;
            int a = m35322a() * this.f37344e;
            ListAdapter listAdapter = this.f37343d;
            if (listAdapter == null || i < a || (i2 = i - a) >= listAdapter.getCount()) {
                return -1L;
            }
            return this.f37343d.getItemId(i2);
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            ListAdapter listAdapter = this.f37343d;
            if (listAdapter != null) {
                return listAdapter.hasStableIds();
            }
            return false;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            int a = m35322a();
            int i2 = this.f37344e;
            int i3 = a * i2;
            if (i < i3) {
                ViewGroup viewGroup2 = this.f37340a.get(i / i2).f37337b;
                if (i % this.f37344e == 0) {
                    return viewGroup2;
                }
                if (view == null) {
                    view = new View(viewGroup.getContext());
                }
                view.setVisibility(4);
                view.setMinimumHeight(viewGroup2.getHeight());
                return view;
            }
            int i4 = i - i3;
            ListAdapter listAdapter = this.f37343d;
            if (listAdapter != null && i4 < listAdapter.getCount()) {
                return this.f37343d.getView(i4, view, viewGroup);
            }
            throw new ArrayIndexOutOfBoundsException(i);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i) {
            int i2;
            int a = m35322a();
            int i3 = this.f37344e;
            int i4 = a * i3;
            if (i >= i4 || i % i3 == 0) {
                ListAdapter listAdapter = this.f37343d;
                if (listAdapter == null || i < i4 || (i2 = i - i4) >= listAdapter.getCount()) {
                    return -2;
                }
                return this.f37343d.getItemViewType(i2);
            }
            ListAdapter listAdapter2 = this.f37343d;
            if (listAdapter2 != null) {
                return listAdapter2.getViewTypeCount();
            }
            return 1;
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            ListAdapter listAdapter = this.f37343d;
            if (listAdapter != null) {
                return listAdapter.getViewTypeCount() + 1;
            }
            return 2;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            this.f37342c.registerObserver(dataSetObserver);
            ListAdapter listAdapter = this.f37343d;
            if (listAdapter != null) {
                listAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            this.f37342c.unregisterObserver(dataSetObserver);
            ListAdapter listAdapter = this.f37343d;
            if (listAdapter != null) {
                listAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Filterable
        public Filter getFilter() {
            if (this.f37345f) {
                return ((Filterable) this.f37343d).getFilter();
            }
            return null;
        }

        @Override // android.widget.WrapperListAdapter
        public ListAdapter getWrappedAdapter() {
            return this.f37343d;
        }

        /* renamed from: b */
        public void m35318b() {
            this.f37342c.notifyChanged();
        }
    }
}
