package com.mixpanel.android.viewcrawler;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mixpanel.android.util.C8435f;
import com.mixpanel.android.viewcrawler.C8458e;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.WeakHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
@TargetApi(16)
/* renamed from: com.mixpanel.android.viewcrawler.l */
/* loaded from: classes3.dex */
public abstract class AbstractC8480l implements C8458e.AbstractC8459a {

    /* renamed from: c */
    private static final String f27418c = "MixpanelAPI.ViewVisitor";

    /* renamed from: a */
    private final List<C8458e.C8461c> f27419a;

    /* renamed from: b */
    private final C8458e f27420b = new C8458e();

    /* renamed from: com.mixpanel.android.viewcrawler.l$h */
    /* loaded from: classes3.dex */
    public interface AbstractC8492h {
        /* renamed from: a */
        void mo42242a(View view, String str, boolean z);
    }

    /* renamed from: com.mixpanel.android.viewcrawler.l$i */
    /* loaded from: classes3.dex */
    public interface AbstractC8493i {
        /* renamed from: a */
        void mo42241a(C8488e eVar);
    }

    /* renamed from: a */
    public abstract void mo42240a();

    /* renamed from: d */
    protected abstract String mo42237d();

    /* renamed from: com.mixpanel.android.viewcrawler.l$e */
    /* loaded from: classes3.dex */
    public static class C8488e {

        /* renamed from: a */
        private final String f27431a;

        /* renamed from: b */
        private final String f27432b;

        public C8488e(String str, String str2) {
            this.f27431a = str;
            this.f27432b = str2;
        }

        /* renamed from: a */
        public String m42246a() {
            return this.f27431a;
        }

        /* renamed from: b */
        public String m42245b() {
            return this.f27432b;
        }
    }

    /* renamed from: com.mixpanel.android.viewcrawler.l$j */
    /* loaded from: classes3.dex */
    public static class C8494j extends AbstractC8480l {

        /* renamed from: a */
        private final C8447a f27445a;

        /* renamed from: b */
        private final C8447a f27446b;

        /* renamed from: d */
        private final Object[] f27448d = new Object[1];

        /* renamed from: c */
        private final WeakHashMap<View, Object> f27447c = new WeakHashMap<>();

        @Override // com.mixpanel.android.viewcrawler.AbstractC8480l
        /* renamed from: d */
        protected String mo42237d() {
            return "Property Mutator";
        }

        @Override // com.mixpanel.android.viewcrawler.AbstractC8480l
        /* renamed from: b */
        public /* bridge */ /* synthetic */ void mo42238b(View view) {
            AbstractC8480l.super.mo42238b(view);
        }

        public C8494j(List<C8458e.C8461c> list, C8447a aVar, C8447a aVar2) {
            super(list);
            this.f27445a = aVar;
            this.f27446b = aVar2;
        }

        @Override // com.mixpanel.android.viewcrawler.AbstractC8480l
        /* renamed from: a */
        public void mo42240a() {
            for (Map.Entry<View, Object> entry : this.f27447c.entrySet()) {
                View key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    Object[] objArr = this.f27448d;
                    objArr[0] = value;
                    this.f27445a.m42354a(key, objArr);
                }
            }
        }

        @Override // com.mixpanel.android.viewcrawler.C8458e.AbstractC8459a
        /* renamed from: a */
        public void mo42239a(View view) {
            if (this.f27446b != null) {
                Object[] a = this.f27445a.m42356a();
                if (1 == a.length) {
                    Object obj = a[0];
                    Object a2 = this.f27446b.m42355a(view);
                    if (obj != a2) {
                        if (obj != null) {
                            if (!(obj instanceof Bitmap) || !(a2 instanceof Bitmap)) {
                                if ((obj instanceof BitmapDrawable) && (a2 instanceof BitmapDrawable)) {
                                    Bitmap bitmap = ((BitmapDrawable) obj).getBitmap();
                                    Bitmap bitmap2 = ((BitmapDrawable) a2).getBitmap();
                                    if (bitmap != null && bitmap.sameAs(bitmap2)) {
                                        return;
                                    }
                                } else if (obj.equals(a2)) {
                                    return;
                                }
                            } else if (((Bitmap) obj).sameAs((Bitmap) a2)) {
                                return;
                            }
                        }
                        if (!(a2 instanceof Bitmap) && !(a2 instanceof BitmapDrawable) && !this.f27447c.containsKey(view)) {
                            Object[] objArr = this.f27448d;
                            objArr[0] = a2;
                            if (this.f27445a.m42352a(objArr)) {
                                this.f27447c.put(view, a2);
                            } else {
                                this.f27447c.put(view, null);
                            }
                        }
                    } else {
                        return;
                    }
                }
            }
            this.f27445a.m42355a(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.mixpanel.android.viewcrawler.l$c */
    /* loaded from: classes3.dex */
    public static class C8486c {
        private C8486c() {
        }

        /* renamed from: a */
        public boolean m42250a(TreeMap<View, List<View>> treeMap) {
            ArrayList arrayList = new ArrayList();
            while (!treeMap.isEmpty()) {
                if (!m42249a(treeMap, treeMap.firstKey(), arrayList)) {
                    return false;
                }
            }
            return true;
        }

        /* renamed from: a */
        private boolean m42249a(TreeMap<View, List<View>> treeMap, View view, List<View> list) {
            if (list.contains(view)) {
                return false;
            }
            if (!treeMap.containsKey(view)) {
                return true;
            }
            List<View> remove = treeMap.remove(view);
            list.add(view);
            int size = remove.size();
            for (int i = 0; i < size; i++) {
                if (!m42249a(treeMap, remove.get(i), list)) {
                    return false;
                }
            }
            list.remove(view);
            return true;
        }
    }

    /* renamed from: com.mixpanel.android.viewcrawler.l$g */
    /* loaded from: classes3.dex */
    public static class C8490g extends AbstractC8480l {

        /* renamed from: d */
        private static final Set<Integer> f27436d = new HashSet(Arrays.asList(0, 1, 5, 7));

        /* renamed from: e */
        private static final Set<Integer> f27437e = new HashSet(Arrays.asList(2, 3, 4, 6, 8));

        /* renamed from: b */
        private final List<C8489f> f27439b;

        /* renamed from: c */
        private final String f27440c;

        /* renamed from: g */
        private final AbstractC8493i f27442g;

        /* renamed from: a */
        private final WeakHashMap<View, int[]> f27438a = new WeakHashMap<>();

        /* renamed from: f */
        private boolean f27441f = true;

        /* renamed from: h */
        private final C8486c f27443h = new C8486c();

        @Override // com.mixpanel.android.viewcrawler.AbstractC8480l
        /* renamed from: d */
        protected String mo42237d() {
            return "Layout Update";
        }

        public C8490g(List<C8458e.C8461c> list, List<C8489f> list2, String str, AbstractC8493i iVar) {
            super(list);
            this.f27439b = list2;
            this.f27440c = str;
            this.f27442g = iVar;
        }

        @Override // com.mixpanel.android.viewcrawler.AbstractC8480l
        /* renamed from: a */
        public void mo42240a() {
            Iterator<Map.Entry<View, int[]>> it2 = this.f27438a.entrySet().iterator();
            while (true) {
                if (it2.hasNext()) {
                    Map.Entry<View, int[]> next = it2.next();
                    View key = next.getKey();
                    int[] value = next.getValue();
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) key.getLayoutParams();
                    for (int i = 0; i < value.length; i++) {
                        layoutParams.addRule(i, value[i]);
                    }
                    key.setLayoutParams(layoutParams);
                } else {
                    this.f27441f = false;
                    return;
                }
            }
        }

        @Override // com.mixpanel.android.viewcrawler.AbstractC8480l
        /* renamed from: b */
        public void mo42238b(View view) {
            if (this.f27441f) {
                m42256c().m42336a(view, m42257b(), this);
            }
        }

        @Override // com.mixpanel.android.viewcrawler.C8458e.AbstractC8459a
        /* renamed from: a */
        public void mo42239a(View view) {
            Set<Integer> set;
            ViewGroup viewGroup = (ViewGroup) view;
            SparseArray<View> sparseArray = new SparseArray<>();
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                int id = childAt.getId();
                if (id > 0) {
                    sparseArray.put(id, childAt);
                }
            }
            int size = this.f27439b.size();
            for (int i2 = 0; i2 < size; i2++) {
                C8489f fVar = this.f27439b.get(i2);
                View view2 = sparseArray.get(fVar.f27433a);
                if (view2 != null) {
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view2.getLayoutParams();
                    int[] iArr = (int[]) layoutParams.getRules().clone();
                    if (iArr[fVar.f27434b] != fVar.f27435c) {
                        if (!this.f27438a.containsKey(view2)) {
                            this.f27438a.put(view2, iArr);
                        }
                        layoutParams.addRule(fVar.f27434b, fVar.f27435c);
                        if (f27436d.contains(Integer.valueOf(fVar.f27434b))) {
                            set = f27436d;
                        } else {
                            set = f27437e.contains(Integer.valueOf(fVar.f27434b)) ? f27437e : null;
                        }
                        if (set == null || m42244a(set, sparseArray)) {
                            view2.setLayoutParams(layoutParams);
                        } else {
                            mo42240a();
                            this.f27442g.mo42241a(new C8488e("circular_dependency", this.f27440c));
                            return;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }

        /* renamed from: a */
        private boolean m42244a(Set<Integer> set, SparseArray<View> sparseArray) {
            TreeMap<View, List<View>> treeMap = new TreeMap<>(new Comparator<View>() { // from class: com.mixpanel.android.viewcrawler.l.g.1
                /* renamed from: a */
                public int compare(View view, View view2) {
                    if (view == view2) {
                        return 0;
                    }
                    if (view == null) {
                        return -1;
                    }
                    if (view2 == null) {
                        return 1;
                    }
                    return view2.hashCode() - view.hashCode();
                }
            });
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                View valueAt = sparseArray.valueAt(i);
                int[] rules = ((RelativeLayout.LayoutParams) valueAt.getLayoutParams()).getRules();
                ArrayList arrayList = new ArrayList();
                for (Integer num : set) {
                    int i2 = rules[num.intValue()];
                    if (i2 > 0 && i2 != valueAt.getId()) {
                        arrayList.add(sparseArray.get(i2));
                    }
                }
                treeMap.put(valueAt, arrayList);
            }
            return this.f27443h.m42250a(treeMap);
        }
    }

    /* renamed from: com.mixpanel.android.viewcrawler.l$f */
    /* loaded from: classes3.dex */
    public static class C8489f {

        /* renamed from: a */
        public final int f27433a;

        /* renamed from: b */
        public final int f27434b;

        /* renamed from: c */
        public final int f27435c;

        public C8489f(int i, int i2, int i3) {
            this.f27433a = i;
            this.f27434b = i2;
            this.f27435c = i3;
        }
    }

    /* renamed from: com.mixpanel.android.viewcrawler.l$a */
    /* loaded from: classes3.dex */
    public static class C8482a extends AbstractC8487d {

        /* renamed from: a */
        private final int f27421a;

        /* renamed from: b */
        private final WeakHashMap<View, C8483a> f27422b = new WeakHashMap<>();

        @Override // com.mixpanel.android.viewcrawler.AbstractC8480l
        /* renamed from: b */
        public /* bridge */ /* synthetic */ void mo42238b(View view) {
            super.mo42238b(view);
        }

        public C8482a(List<C8458e.C8461c> list, int i, String str, AbstractC8492h hVar) {
            super(list, str, hVar, false);
            this.f27421a = i;
        }

        @Override // com.mixpanel.android.viewcrawler.AbstractC8480l
        /* renamed from: a */
        public void mo42240a() {
            for (Map.Entry<View, C8483a> entry : this.f27422b.entrySet()) {
                View key = entry.getKey();
                C8483a value = entry.getValue();
                View.AccessibilityDelegate d = m42254d(key);
                if (d == value) {
                    key.setAccessibilityDelegate(value.m42253a());
                } else if (d instanceof C8483a) {
                    ((C8483a) d).m42252a(value);
                }
            }
            this.f27422b.clear();
        }

        @Override // com.mixpanel.android.viewcrawler.C8458e.AbstractC8459a
        /* renamed from: a */
        public void mo42239a(View view) {
            View.AccessibilityDelegate d = m42254d(view);
            if (!(d instanceof C8483a) || !((C8483a) d).m42251a(m42247e())) {
                C8483a aVar = new C8483a(d);
                view.setAccessibilityDelegate(aVar);
                this.f27422b.put(view, aVar);
            }
        }

        @Override // com.mixpanel.android.viewcrawler.AbstractC8480l
        /* renamed from: d */
        protected String mo42237d() {
            return m42247e() + " event when (" + this.f27421a + ")";
        }

        /* renamed from: d */
        private View.AccessibilityDelegate m42254d(View view) {
            try {
                return (View.AccessibilityDelegate) view.getClass().getMethod("getAccessibilityDelegate", new Class[0]).invoke(view, new Object[0]);
            } catch (IllegalAccessException | NoSuchMethodException unused) {
                return null;
            } catch (InvocationTargetException e) {
                C8435f.m42386d(AbstractC8480l.f27418c, "getAccessibilityDelegate threw an exception when called.", e);
                return null;
            }
        }

        /* renamed from: com.mixpanel.android.viewcrawler.l$a$a */
        /* loaded from: classes3.dex */
        private class C8483a extends View.AccessibilityDelegate {

            /* renamed from: b */
            private View.AccessibilityDelegate f27424b;

            public C8483a(View.AccessibilityDelegate accessibilityDelegate) {
                this.f27424b = accessibilityDelegate;
            }

            /* renamed from: a */
            public View.AccessibilityDelegate m42253a() {
                return this.f27424b;
            }

            /* renamed from: a */
            public boolean m42251a(String str) {
                if (C8482a.this.m42247e() == str) {
                    return true;
                }
                View.AccessibilityDelegate accessibilityDelegate = this.f27424b;
                if (accessibilityDelegate instanceof C8483a) {
                    return ((C8483a) accessibilityDelegate).m42251a(str);
                }
                return false;
            }

            /* renamed from: a */
            public void m42252a(C8483a aVar) {
                View.AccessibilityDelegate accessibilityDelegate = this.f27424b;
                if (accessibilityDelegate == aVar) {
                    this.f27424b = aVar.m42253a();
                } else if (accessibilityDelegate instanceof C8483a) {
                    ((C8483a) accessibilityDelegate).m42252a(aVar);
                }
            }

            @Override // android.view.View.AccessibilityDelegate
            public void sendAccessibilityEvent(View view, int i) {
                if (i == C8482a.this.f27421a) {
                    C8482a.this.m42248c(view);
                }
                View.AccessibilityDelegate accessibilityDelegate = this.f27424b;
                if (accessibilityDelegate != null) {
                    accessibilityDelegate.sendAccessibilityEvent(view, i);
                }
            }
        }
    }

    /* renamed from: com.mixpanel.android.viewcrawler.l$b */
    /* loaded from: classes3.dex */
    public static class C8484b extends AbstractC8487d {

        /* renamed from: a */
        private final Map<TextView, TextWatcher> f27425a = new HashMap();

        @Override // com.mixpanel.android.viewcrawler.AbstractC8480l
        /* renamed from: b */
        public /* bridge */ /* synthetic */ void mo42238b(View view) {
            super.mo42238b(view);
        }

        public C8484b(List<C8458e.C8461c> list, String str, AbstractC8492h hVar) {
            super(list, str, hVar, true);
        }

        @Override // com.mixpanel.android.viewcrawler.AbstractC8480l
        /* renamed from: a */
        public void mo42240a() {
            for (Map.Entry<TextView, TextWatcher> entry : this.f27425a.entrySet()) {
                entry.getKey().removeTextChangedListener(entry.getValue());
            }
            this.f27425a.clear();
        }

        @Override // com.mixpanel.android.viewcrawler.C8458e.AbstractC8459a
        /* renamed from: a */
        public void mo42239a(View view) {
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                C8485a aVar = new C8485a(textView);
                TextWatcher textWatcher = this.f27425a.get(textView);
                if (textWatcher != null) {
                    textView.removeTextChangedListener(textWatcher);
                }
                textView.addTextChangedListener(aVar);
                this.f27425a.put(textView, aVar);
            }
        }

        @Override // com.mixpanel.android.viewcrawler.AbstractC8480l
        /* renamed from: d */
        protected String mo42237d() {
            return m42247e() + " on Text Change";
        }

        /* renamed from: com.mixpanel.android.viewcrawler.l$b$a */
        /* loaded from: classes3.dex */
        private class C8485a implements TextWatcher {

            /* renamed from: b */
            private final View f27427b;

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            public C8485a(View view) {
                this.f27427b = view;
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                C8484b.this.m42248c(this.f27427b);
            }
        }
    }

    /* renamed from: com.mixpanel.android.viewcrawler.l$k */
    /* loaded from: classes3.dex */
    public static class C8495k extends AbstractC8487d {

        /* renamed from: a */
        private boolean f27449a = false;

        @Override // com.mixpanel.android.viewcrawler.AbstractC8480l
        /* renamed from: a */
        public void mo42240a() {
        }

        @Override // com.mixpanel.android.viewcrawler.AbstractC8480l
        /* renamed from: b */
        public /* bridge */ /* synthetic */ void mo42238b(View view) {
            super.mo42238b(view);
        }

        public C8495k(List<C8458e.C8461c> list, String str, AbstractC8492h hVar) {
            super(list, str, hVar, false);
        }

        @Override // com.mixpanel.android.viewcrawler.C8458e.AbstractC8459a
        /* renamed from: a */
        public void mo42239a(View view) {
            if (view != null && !this.f27449a) {
                m42248c(view);
            }
            this.f27449a = view != null;
        }

        @Override // com.mixpanel.android.viewcrawler.AbstractC8480l
        /* renamed from: d */
        protected String mo42237d() {
            return m42247e() + " when Detected";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.mixpanel.android.viewcrawler.l$d */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC8487d extends AbstractC8480l {

        /* renamed from: a */
        private final AbstractC8492h f27428a;

        /* renamed from: b */
        private final String f27429b;

        /* renamed from: c */
        private final boolean f27430c;

        public AbstractC8487d(List<C8458e.C8461c> list, String str, AbstractC8492h hVar, boolean z) {
            super(list);
            this.f27428a = hVar;
            this.f27429b = str;
            this.f27430c = z;
        }

        /* renamed from: c */
        protected void m42248c(View view) {
            this.f27428a.mo42242a(view, this.f27429b, this.f27430c);
        }

        /* renamed from: e */
        protected String m42247e() {
            return this.f27429b;
        }
    }

    /* renamed from: b */
    public void mo42238b(View view) {
        this.f27420b.m42336a(view, this.f27419a, this);
    }

    protected AbstractC8480l(List<C8458e.C8461c> list) {
        this.f27419a = list;
    }

    /* renamed from: b */
    protected List<C8458e.C8461c> m42257b() {
        return this.f27419a;
    }

    /* renamed from: c */
    protected C8458e m42256c() {
        return this.f27420b;
    }
}
