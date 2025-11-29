package com.duoduo.ui.widgets;

import android.annotation.TargetApi;
import android.content.Context;
import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.WrapperListAdapter;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class GridViewWithHeaderAndFooter extends GridView {
    public static boolean DEBUG = false;

    /* renamed from: j  reason: collision with root package name */
    private static final String f4483j = "GridViewHeaderAndFooter";

    /* renamed from: a  reason: collision with root package name */
    private AdapterView.OnItemClickListener f4484a;

    /* renamed from: b  reason: collision with root package name */
    private AdapterView.OnItemLongClickListener f4485b;

    /* renamed from: c  reason: collision with root package name */
    private int f4486c = -1;

    /* renamed from: d  reason: collision with root package name */
    private View f4487d = null;

    /* renamed from: e  reason: collision with root package name */
    private int f4488e = -1;

    /* renamed from: f  reason: collision with root package name */
    private ArrayList<b> f4489f = new ArrayList<>();

    /* renamed from: g  reason: collision with root package name */
    private ArrayList<b> f4490g = new ArrayList<>();

    /* renamed from: h  reason: collision with root package name */
    private ListAdapter f4491h;

    /* renamed from: i  reason: collision with root package name */
    private e f4492i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {
        /* renamed from: ًٌٌٌٍٍَُُُِِّّّّٟٖٜٟٜٖٟٚٙٝٝٔٗٚٝٞٝٚٗٙٔ٘ٚٔ  reason: not valid java name and contains not printable characters */
        private static int m3581(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 6116495;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٌٌٍٍٍٍَِِِّّْْٖٟٕٜٟٖٖٔٚٓٔٙٝٞ٘٘ٝٛٗٝٓٛ  reason: not valid java name and contains not printable characters */
        private static String m3582(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 'l'));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 38079));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 54190));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public View f4493a;

        /* renamed from: b  reason: collision with root package name */
        public ViewGroup f4494b;

        /* renamed from: c  reason: collision with root package name */
        public Object f4495c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f4496d;

        private b() {
        }

        /* renamed from: ًًٌٌٍٍٍُِِِّّْْٟٕٟٜٕٟٖٜٝٙٚٝٞٛٔٗ٘ٞٗٚ٘ٚٔٙٙ  reason: not valid java name and contains not printable characters */
        private static String m3583(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 1889));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 41504));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 55894));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍَُُِِِّّْٜٟٜٜٟٖٟٜٟٕٕٝٛٗٗ٘ٓٚٞٛٝٛٛٚٙٚ٘ٛ  reason: not valid java name and contains not printable characters */
        private static int m3584(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1753355724;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class c extends FrameLayout {
        public c(Context context) {
            super(context);
        }

        /* renamed from: ًًٌٍََُِِّّّّْْٕٖٟٟٕٕٖٟٜٟٞٓٞٗٓٙ٘ٗٙٙٝٞٔٚٔ  reason: not valid java name and contains not printable characters */
        private static String m3585(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 36382));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 38239));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 61462));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍٍُِّْْٕٜٖٟٜٟٟٖٟٕٔٔٛٙٗٙٚٙٓ٘ٞٙٓٚٚٛ٘ٝٞ  reason: not valid java name and contains not printable characters */
        private static int m3586(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1633068642);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
            int paddingLeft = GridViewWithHeaderAndFooter.this.getPaddingLeft() + getPaddingLeft();
            if (paddingLeft != i2) {
                offsetLeftAndRight(paddingLeft - i2);
            }
            super.onLayout(z, i2, i3, i4, i5);
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i2, int i3) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((GridViewWithHeaderAndFooter.this.getMeasuredWidth() - GridViewWithHeaderAndFooter.this.getPaddingLeft()) - GridViewWithHeaderAndFooter.this.getPaddingRight(), View.MeasureSpec.getMode(i2)), i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d implements WrapperListAdapter, Filterable {

        /* renamed from: k  reason: collision with root package name */
        static final ArrayList<b> f4498k = new ArrayList<>();

        /* renamed from: b  reason: collision with root package name */
        private final ListAdapter f4500b;

        /* renamed from: c  reason: collision with root package name */
        ArrayList<b> f4501c;

        /* renamed from: d  reason: collision with root package name */
        ArrayList<b> f4502d;

        /* renamed from: g  reason: collision with root package name */
        boolean f4505g;

        /* renamed from: h  reason: collision with root package name */
        private final boolean f4506h;

        /* renamed from: a  reason: collision with root package name */
        private final DataSetObservable f4499a = new DataSetObservable();

        /* renamed from: e  reason: collision with root package name */
        private int f4503e = 1;

        /* renamed from: f  reason: collision with root package name */
        private int f4504f = -1;

        /* renamed from: i  reason: collision with root package name */
        private boolean f4507i = true;

        /* renamed from: j  reason: collision with root package name */
        private boolean f4508j = false;

        public d(ArrayList<b> arrayList, ArrayList<b> arrayList2, ListAdapter listAdapter) {
            boolean z = true;
            this.f4500b = listAdapter;
            this.f4506h = listAdapter instanceof Filterable;
            if (arrayList == null) {
                this.f4501c = f4498k;
            } else {
                this.f4501c = arrayList;
            }
            if (arrayList2 == null) {
                this.f4502d = f4498k;
            } else {
                this.f4502d = arrayList2;
            }
            this.f4505g = (!a(this.f4501c) || !a(this.f4502d)) ? false : z;
        }

        private int d() {
            double ceil = Math.ceil((this.f4500b.getCount() * 1.0f) / this.f4503e);
            double d2 = this.f4503e;
            Double.isNaN(d2);
            return (int) (ceil * d2);
        }

        /* renamed from: ًًًٌََُُِِّْْٕٜٕٜٖٜٟٟٗٔٓٙٗٝٞٚٛٓ٘ٛٗٙ٘ٙٛٛٓ  reason: not valid java name and contains not printable characters */
        private static String m3587(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 35258));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 48511));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 25988));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًًًٌٌٍٍَََِِْْٜٕٜٕٙ٘ٗٝٞ٘ٗ٘ٗٓٛٞٛٝٛٔٔٔٚ  reason: not valid java name and contains not printable characters */
        private static int m3588(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1442933765);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public void a(int i2) {
            if (i2 >= 1 && this.f4503e != i2) {
                this.f4503e = i2;
                c();
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f4500b;
            return listAdapter == null || (this.f4505g && listAdapter.areAllItemsEnabled());
        }

        public void b(int i2) {
            this.f4504f = i2;
        }

        public void c() {
            this.f4499a.notifyChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            if (this.f4500b != null) {
                return ((a() + b()) * this.f4503e) + d();
            }
            return (a() + b()) * this.f4503e;
        }

        @Override // android.widget.Filterable
        public Filter getFilter() {
            if (this.f4506h) {
                return ((Filterable) this.f4500b).getFilter();
            }
            return null;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i2) {
            int b2 = b();
            int i3 = this.f4503e;
            int i4 = b2 * i3;
            if (i2 >= i4) {
                int i5 = i2 - i4;
                int i6 = 0;
                if (this.f4500b == null || i5 >= (i6 = d())) {
                    int i7 = i5 - i6;
                    if (i7 % this.f4503e == 0) {
                        return this.f4502d.get(i7).f4495c;
                    }
                    return null;
                } else if (i5 < this.f4500b.getCount()) {
                    return this.f4500b.getItem(i5);
                } else {
                    return null;
                }
            } else if (i2 % i3 == 0) {
                return this.f4501c.get(i2 / i3).f4495c;
            } else {
                return null;
            }
        }

        @Override // android.widget.Adapter
        public long getItemId(int i2) {
            int i3;
            int b2 = b() * this.f4503e;
            ListAdapter listAdapter = this.f4500b;
            if (listAdapter == null || i2 < b2 || (i3 = i2 - b2) >= listAdapter.getCount()) {
                return -1L;
            }
            return this.f4500b.getItemId(i3);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i2) {
            int i3;
            int i4;
            int b2 = b() * this.f4503e;
            ListAdapter listAdapter = this.f4500b;
            int viewTypeCount = listAdapter == null ? 0 : listAdapter.getViewTypeCount() - 1;
            int i5 = -2;
            if (this.f4507i && i2 < b2) {
                if (i2 == 0 && this.f4508j) {
                    i5 = this.f4501c.size() + viewTypeCount + this.f4502d.size() + 1 + 1;
                }
                int i6 = this.f4503e;
                if (i2 % i6 != 0) {
                    i5 = (i2 / i6) + 1 + viewTypeCount;
                }
            }
            int i7 = i2 - b2;
            if (this.f4500b != null) {
                i3 = d();
                if (i7 >= 0 && i7 < i3) {
                    if (i7 < this.f4500b.getCount()) {
                        i5 = this.f4500b.getItemViewType(i7);
                    } else if (this.f4507i) {
                        i5 = this.f4501c.size() + viewTypeCount + 1;
                    }
                }
            } else {
                i3 = 0;
            }
            if (this.f4507i && (i4 = i7 - i3) >= 0 && i4 < getCount() && i4 % this.f4503e != 0) {
                i5 = viewTypeCount + this.f4501c.size() + 1 + (i4 / this.f4503e) + 1;
            }
            if (GridViewWithHeaderAndFooter.DEBUG) {
                com.duoduo.util.v0.a.a(m3587("觽봍旭ﾛ觬봖旡ﾈ觲봚日ﾛ觟봍旅ﾑ觞봹旫ﾐ觎봚时").intern(), String.format(m3587("觝봚旰ﾶ觎봚早ﾩ觓봚旳ﾫ觃봏旡ￅ覚봏旫ﾌ覀뵟斡ﾌ視뵟时ﾚ觉봊旨ﾋ覀뵟斡ﾌ").intern(), Integer.valueOf(i2), Integer.valueOf(i5), Boolean.valueOf(this.f4507i), Boolean.valueOf(this.f4508j)));
            }
            return i5;
        }

        @Override // android.widget.Adapter
        public View getView(int i2, View view, ViewGroup viewGroup) {
            int i3 = 0;
            if (GridViewWithHeaderAndFooter.DEBUG) {
                Object[] objArr = new Object[2];
                objArr[0] = Integer.valueOf(i2);
                objArr[1] = Boolean.valueOf(view == null);
                com.duoduo.util.v0.a.a(m3587("觽봍旭ﾛ觬봖旡ﾈ觲봚日ﾛ觟봍旅ﾑ觞봹旫ﾐ觎봚时").intern(), String.format(m3587("觝봚旰ﾩ觓봚旳ￅ覚뵚旷ￓ覚봍旡ﾊ觉봚无ￅ覚뵚旷").intern(), objArr));
            }
            int b2 = b();
            int i4 = this.f4503e;
            int i5 = b2 * i4;
            if (i2 < i5) {
                ViewGroup viewGroup2 = this.f4501c.get(i2 / i4).f4494b;
                if (i2 % this.f4503e == 0) {
                    return viewGroup2;
                }
                if (view == null) {
                    view = new View(viewGroup.getContext());
                }
                view.setVisibility(4);
                view.setMinimumHeight(viewGroup2.getHeight());
                return view;
            }
            int i6 = i2 - i5;
            if (this.f4500b == null || i6 >= (i3 = d())) {
                int i7 = i6 - i3;
                if (i7 < getCount()) {
                    ViewGroup viewGroup3 = this.f4502d.get(i7 / this.f4503e).f4494b;
                    if (i2 % this.f4503e == 0) {
                        return viewGroup3;
                    }
                    if (view == null) {
                        view = new View(viewGroup.getContext());
                    }
                    view.setVisibility(4);
                    view.setMinimumHeight(viewGroup3.getHeight());
                    return view;
                }
                throw new ArrayIndexOutOfBoundsException(i2);
            } else if (i6 < this.f4500b.getCount()) {
                return this.f4500b.getView(i6, view, viewGroup);
            } else {
                if (view == null) {
                    view = new View(viewGroup.getContext());
                }
                view.setVisibility(4);
                view.setMinimumHeight(this.f4504f);
                return view;
            }
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            ListAdapter listAdapter = this.f4500b;
            int viewTypeCount = listAdapter == null ? 1 : listAdapter.getViewTypeCount();
            if (this.f4507i) {
                int size = this.f4501c.size() + 1 + this.f4502d.size();
                if (this.f4508j) {
                    size++;
                }
                viewTypeCount += size;
            }
            if (GridViewWithHeaderAndFooter.DEBUG) {
                com.duoduo.util.v0.a.a(m3587("觽봍旭ﾛ觬봖旡ﾈ觲봚日ﾛ觟봍旅ﾑ觞봹旫ﾐ觎봚时").intern(), String.format(m3587("觝봚旰ﾩ觓봚旳ﾫ觃봏旡ﾼ觕봊旪ﾋ覀뵟斡ﾌ").intern(), Integer.valueOf(viewTypeCount)));
            }
            return viewTypeCount;
        }

        @Override // android.widget.WrapperListAdapter
        public ListAdapter getWrappedAdapter() {
            return this.f4500b;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            ListAdapter listAdapter = this.f4500b;
            return listAdapter != null && listAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            ListAdapter listAdapter = this.f4500b;
            return listAdapter == null || listAdapter.isEmpty();
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i2) {
            int i3;
            int b2 = b();
            int i4 = this.f4503e;
            int i5 = b2 * i4;
            if (i2 < i5) {
                return i2 % i4 == 0 && this.f4501c.get(i2 / i4).f4496d;
            }
            int i6 = i2 - i5;
            if (this.f4500b != null) {
                i3 = d();
                if (i6 < i3) {
                    return i6 < this.f4500b.getCount() && this.f4500b.isEnabled(i6);
                }
            } else {
                i3 = 0;
            }
            int i7 = i6 - i3;
            int i8 = this.f4503e;
            return i7 % i8 == 0 && this.f4502d.get(i7 / i8).f4496d;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            this.f4499a.registerObserver(dataSetObserver);
            ListAdapter listAdapter = this.f4500b;
            if (listAdapter != null) {
                listAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            this.f4499a.unregisterObserver(dataSetObserver);
            ListAdapter listAdapter = this.f4500b;
            if (listAdapter != null) {
                listAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }

        public int b() {
            return this.f4501c.size();
        }

        public boolean b(View view) {
            boolean z = false;
            for (int i2 = 0; i2 < this.f4501c.size(); i2++) {
                if (this.f4501c.get(i2).f4493a == view) {
                    this.f4501c.remove(i2);
                    if (a(this.f4501c) && a(this.f4502d)) {
                        z = true;
                    }
                    this.f4505g = z;
                    this.f4499a.notifyChanged();
                    return true;
                }
            }
            return false;
        }

        public int a() {
            return this.f4502d.size();
        }

        private boolean a(ArrayList<b> arrayList) {
            if (arrayList == null) {
                return true;
            }
            Iterator<b> it = arrayList.iterator();
            while (it.hasNext()) {
                if (!it.next().f4496d) {
                    return false;
                }
            }
            return true;
        }

        public boolean a(View view) {
            boolean z = false;
            for (int i2 = 0; i2 < this.f4502d.size(); i2++) {
                if (this.f4502d.get(i2).f4493a == view) {
                    this.f4502d.remove(i2);
                    if (a(this.f4501c) && a(this.f4502d)) {
                        z = true;
                    }
                    this.f4505g = z;
                    this.f4499a.notifyChanged();
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class e implements AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener {
        private e() {
        }

        /* renamed from: ًًًٍٍَُُُُّْْْٖٜٜٕٕٟٖٕٕٗٗٞ٘ٔٚٓٞٚٔٗٛٛٚٝٞ٘  reason: not valid java name and contains not printable characters */
        private static String m3589(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 44633));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 7584));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 10013));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٍٍَُِِِّّّّْٖٕٟٖٜٟٖٕٚٔ٘٘ٞٙٝٝٓٚٝٞ٘ٙٔ  reason: not valid java name and contains not printable characters */
        private static int m3590(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 867586748;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
            int headerViewCount;
            if (GridViewWithHeaderAndFooter.this.f4484a != null && (headerViewCount = i2 - (GridViewWithHeaderAndFooter.this.getHeaderViewCount() * GridViewWithHeaderAndFooter.this.e())) >= 0) {
                GridViewWithHeaderAndFooter.this.f4484a.onItemClick(adapterView, view, headerViewCount, j2);
            }
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i2, long j2) {
            int headerViewCount;
            if (GridViewWithHeaderAndFooter.this.f4485b == null || (headerViewCount = i2 - (GridViewWithHeaderAndFooter.this.getHeaderViewCount() * GridViewWithHeaderAndFooter.this.e())) < 0) {
                return true;
            }
            GridViewWithHeaderAndFooter.this.f4485b.onItemLongClick(adapterView, view, headerViewCount, j2);
            return true;
        }

        /* synthetic */ e(GridViewWithHeaderAndFooter gridViewWithHeaderAndFooter, a aVar) {
            this();
        }
    }

    public GridViewWithHeaderAndFooter(Context context) {
        super(context);
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(11)
    public int e() {
        if (Build.VERSION.SDK_INT >= 11) {
            return super.getNumColumns();
        }
        try {
            Field declaredField = GridView.class.getDeclaredField(m3579("㮢♌\udf89ﾒ㮌♭\udf90ﾊ㮢♬\udf8f").intern());
            declaredField.setAccessible(true);
            return declaredField.getInt(this);
        } catch (Exception unused) {
            int i2 = this.f4486c;
            if (i2 != -1) {
                return i2;
            }
            throw new RuntimeException(m3579("㮌♣\udf92\uffdf㮡♭\udf88\uffdf㮫♧\udf88ﾚ㮽♯\udf95ﾑ㮪☢\udf88ﾗ㮪☢\udf91ﾱ㮺♯\udfbfﾐ㮣♷\udf91ﾑ㮼☢\udf9aﾐ㮽☢\udf88ﾗ㮦♱\udfdcﾾ㮟♋\udfdcﾏ㮣♣\udf88ﾙ㮠♰\udf91ￓ㯯♲\udf90ﾚ㮮♱\udf99\uffdf㮬♣\udf90ﾓ㯯♱\udf99ﾋ㮁♷\udf91ﾼ㮠♮\udf89ﾒ㮡♱\udfdcﾋ㮠☢\udf8fﾚ㮻☢\udf95ﾋ㯡").intern());
        }
    }

    private void f() {
    }

    /* renamed from: ًًًًٌٍَََُُُُِِِٖٜٖٕٜٖٜٜٕٕٖٞ٘ٛٔٔٓٙٗٙٙٗٗٝ  reason: not valid java name and contains not printable characters */
    private static String m3579(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 15311));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 9730));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 57340));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٍٍٍٍَُُّّْٜٖٟٟٖٖٛٝٛٝٞٝٓٙٔٛٓٗٗٔٓٝٓٛٓٔ  reason: not valid java name and contains not printable characters */
    private static int m3580(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1058430872;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public boolean d(View view) {
        boolean z = false;
        if (this.f4489f.size() > 0) {
            ListAdapter adapter = getAdapter();
            if (adapter != null && ((d) adapter).b(view)) {
                z = true;
            }
            a(view, this.f4489f);
        }
        return z;
    }

    public int getFooterViewCount() {
        return this.f4490g.size();
    }

    public int getHeaderViewCount() {
        return this.f4489f.size();
    }

    @Override // android.widget.GridView
    public int getHorizontalSpacing() {
        int i2;
        try {
            if (Build.VERSION.SDK_INT < 16) {
                Field declaredField = GridView.class.getDeclaredField(m3579("㮢♊\udf93ﾍ㮦♸\udf93ﾑ㮻♣\udf90ﾬ㮿♣\udf9fﾖ㮡♥").intern());
                declaredField.setAccessible(true);
                i2 = declaredField.getInt(this);
            } else {
                i2 = super.getHorizontalSpacing();
            }
            return i2;
        } catch (Exception unused) {
            return 0;
        }
    }

    public ListAdapter getOriginalAdapter() {
        return this.f4491h;
    }

    public int getRowHeight() {
        int i2 = this.f4488e;
        if (i2 > 0) {
            return i2;
        }
        ListAdapter adapter = getAdapter();
        int e2 = e();
        if (adapter == null || adapter.getCount() <= (this.f4489f.size() + this.f4490g.size()) * e2) {
            return -1;
        }
        int c2 = c();
        View view = getAdapter().getView(e2 * this.f4489f.size(), this.f4487d, this);
        AbsListView.LayoutParams layoutParams = (AbsListView.LayoutParams) view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new AbsListView.LayoutParams(-1, -2, 0);
            view.setLayoutParams(layoutParams);
        }
        view.measure(GridView.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(c2, 1073741824), 0, layoutParams.width), GridView.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(0, 0), 0, layoutParams.height));
        this.f4487d = view;
        this.f4488e = view.getMeasuredHeight();
        return this.f4488e;
    }

    @Override // android.widget.GridView
    public int getVerticalSpacing() {
        int i2;
        try {
            if (Build.VERSION.SDK_INT < 16) {
                Field declaredField = GridView.class.getDeclaredField(m3579("㮢♔\udf99ﾍ㮻♫\udf9fﾞ㮣♑\udf8cﾞ㮬♫\udf92ﾘ").intern());
                declaredField.setAccessible(true);
                i2 = declaredField.getInt(this);
            } else {
                i2 = super.getVerticalSpacing();
            }
            return i2;
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f4487d = null;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        ListAdapter adapter = getAdapter();
        if (adapter != null && (adapter instanceof d)) {
            d dVar = (d) adapter;
            dVar.a(e());
            dVar.b(getRowHeight());
        }
    }

    @Override // android.view.ViewGroup
    public void setClipChildren(boolean z) {
    }

    public void setClipChildrenSupper(boolean z) {
        super.setClipChildren(false);
    }

    @Override // android.widget.GridView
    public void setNumColumns(int i2) {
        super.setNumColumns(i2);
        this.f4486c = i2;
        ListAdapter adapter = getAdapter();
        if (adapter != null && (adapter instanceof d)) {
            ((d) adapter).a(i2);
        }
    }

    @Override // android.widget.AdapterView
    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.f4484a = onItemClickListener;
        super.setOnItemClickListener(d());
    }

    @Override // android.widget.AdapterView
    public void setOnItemLongClickListener(AdapterView.OnItemLongClickListener onItemLongClickListener) {
        this.f4485b = onItemLongClickListener;
        super.setOnItemLongClickListener(d());
    }

    public void a(View view) {
        a(view, null, true);
    }

    public void b(View view) {
        b(view, null, true);
    }

    public boolean c(View view) {
        boolean z = false;
        if (this.f4490g.size() > 0) {
            ListAdapter adapter = getAdapter();
            if (adapter != null && ((d) adapter).a(view)) {
                z = true;
            }
            a(view, this.f4490g);
        }
        return z;
    }

    @Override // android.widget.GridView, android.widget.AbsListView
    public void setAdapter(ListAdapter listAdapter) {
        this.f4491h = listAdapter;
        if (this.f4489f.size() > 0 || this.f4490g.size() > 0) {
            d dVar = new d(this.f4489f, this.f4490g, listAdapter);
            int e2 = e();
            if (e2 > 1) {
                dVar.a(e2);
            }
            dVar.b(getRowHeight());
            super.setAdapter((ListAdapter) dVar);
            return;
        }
        super.setAdapter(listAdapter);
    }

    public void a(View view, Object obj, boolean z) {
        ListAdapter adapter = getAdapter();
        if (adapter == null || (adapter instanceof d)) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            b bVar = new b(null);
            c cVar = new c(getContext());
            if (layoutParams != null) {
                view.setLayoutParams(new FrameLayout.LayoutParams(layoutParams.width, layoutParams.height));
                cVar.setLayoutParams(new AbsListView.LayoutParams(layoutParams.width, layoutParams.height));
            }
            cVar.addView(view);
            bVar.f4493a = view;
            bVar.f4494b = cVar;
            bVar.f4495c = obj;
            bVar.f4496d = z;
            this.f4490g.add(bVar);
            if (adapter != null) {
                ((d) adapter).c();
                return;
            }
            return;
        }
        throw new IllegalStateException(m3579("㮌♣\udf92ﾑ㮠♶\udfdcﾞ㮫♦\udfdcﾗ㮪♣\udf98ﾚ㮽☢\udf8aﾖ㮪♵\udfdcﾋ㮠☢\udf9bﾍ㮦♦\udfdcￒ㯢☢\udf8fﾚ㮻♃\udf98ﾞ㮿♶\udf99ﾍ㯯♪\udf9dﾌ㯯♣\udf90ﾍ㮪♣\udf98ﾆ㯯♠\udf99ﾚ㮡☢\udf9fﾞ㮣♮\udf99ﾛ㯡").intern());
    }

    public void b(View view, Object obj, boolean z) {
        ListAdapter adapter = getAdapter();
        if (adapter == null || (adapter instanceof d)) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            b bVar = new b(null);
            c cVar = new c(getContext());
            if (layoutParams != null) {
                view.setLayoutParams(new FrameLayout.LayoutParams(layoutParams.width, layoutParams.height));
                cVar.setLayoutParams(new AbsListView.LayoutParams(layoutParams.width, layoutParams.height));
            }
            cVar.addView(view);
            bVar.f4493a = view;
            bVar.f4494b = cVar;
            bVar.f4495c = obj;
            bVar.f4496d = z;
            this.f4489f.add(bVar);
            if (adapter != null) {
                ((d) adapter).c();
                return;
            }
            return;
        }
        throw new IllegalStateException(m3579("㮌♣\udf92ﾑ㮠♶\udfdcﾞ㮫♦\udfdcﾗ㮪♣\udf98ﾚ㮽☢\udf8aﾖ㮪♵\udfdcﾋ㮠☢\udf9bﾍ㮦♦\udfdcￒ㯢☢\udf8fﾚ㮻♃\udf98ﾞ㮿♶\udf99ﾍ㯯♪\udf9dﾌ㯯♣\udf90ﾍ㮪♣\udf98ﾆ㯯♠\udf99ﾚ㮡☢\udf9fﾞ㮣♮\udf99ﾛ㯡").intern());
    }

    private e d() {
        if (this.f4492i == null) {
            this.f4492i = new e(this, null);
        }
        return this.f4492i;
    }

    @TargetApi(16)
    private int c() {
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getColumnWidth();
        }
        try {
            Field declaredField = GridView.class.getDeclaredField(m3579("㮢♁\udf93ﾓ㮺♯\udf92ﾨ㮦♦\udf88ﾗ").intern());
            declaredField.setAccessible(true);
            return declaredField.getInt(this);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2);
        } catch (NoSuchFieldException e3) {
            throw new RuntimeException(e3);
        }
    }

    public GridViewWithHeaderAndFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        f();
    }

    public GridViewWithHeaderAndFooter(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        f();
    }

    private void a(View view, ArrayList<b> arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (arrayList.get(i2).f4493a == view) {
                arrayList.remove(i2);
                return;
            }
        }
    }

    @TargetApi(11)
    public void b() {
        int count = getAdapter().getCount() - 1;
        if (Build.VERSION.SDK_INT >= 11) {
            smoothScrollToPositionFromTop(count, 0);
        } else {
            setSelection(count);
        }
    }

    public void a() {
        this.f4488e = -1;
    }

    @TargetApi(11)
    public void b(int i2) {
        int count = getAdapter().getCount() - 1;
        if (Build.VERSION.SDK_INT >= 11) {
            smoothScrollToPositionFromTop(count, 0, i2);
        } else {
            setSelection(count);
        }
    }

    public int a(int i2) {
        if (i2 >= 0) {
            return this.f4489f.get(i2).f4493a.getMeasuredHeight();
        }
        return 0;
    }
}
