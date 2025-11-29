package tencent.p182f3;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.umeng.analytics.pro.UContent;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericSignatureFormatError;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.MalformedParameterizedTypeException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import tencent.View$OnClickListenerC0979b;
import tencent.p019a.AbstractC0809c;
import tencent.p019a.LoadMoreModule;
import tencent.p019a.View$OnClickListenerC0808b;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.GridSpanSizeLookup;
import tencent.p244h3.OnItemChildClickListener;
import tencent.p275i3.EnumC2355b;
import tencent.p455ns.TypeCastException;
import tencent.p486os.C4211b;
import tencent.p676v1.C5708a;
import tencent.p703vs.C5964j;

/* renamed from: tencent.f3.b */
/* loaded from: classes.dex */
public abstract class BaseQuickAdapter<T, VH extends BaseViewHolder> extends RecyclerView.AbstractC0158g<VH> {

    /* renamed from: a */
    public List<T> f8752a;

    /* renamed from: b */
    public boolean f8753b;

    /* renamed from: c */
    public boolean f8754c;

    /* renamed from: d */
    public boolean f8755d;

    /* renamed from: e */
    public LinearLayout f8756e;

    /* renamed from: f */
    public FrameLayout f8757f;

    /* renamed from: g */
    public int f8758g;

    /* renamed from: h */
    public GridSpanSizeLookup f8759h;

    /* renamed from: i */
    public AbstractC2229c f8760i;

    /* renamed from: j */
    public OnItemChildClickListener f8761j;

    /* renamed from: k */
    public LoadMoreModule f8762k;

    /* renamed from: l */
    public Context f8763l;

    /* renamed from: m */
    public RecyclerView f8764m;

    /* renamed from: n */
    public final LinkedHashSet<Integer> f8765n;

    /* renamed from: o */
    public final LinkedHashSet<Integer> f8766o;

    /* renamed from: p */
    public final int f8767p;

    /* compiled from: BaseQuickAdapter.kt */
    /* renamed from: tencent.f3.b$a */
    /* loaded from: classes.dex */
    public static final class C1829a extends GridLayoutManager.AbstractC0142c {

        /* renamed from: c */
        public final /* synthetic */ RecyclerView.AbstractC0169o f8768c;

        /* renamed from: d */
        public final /* synthetic */ GridLayoutManager.AbstractC0142c f8769d;

        public C1829a(RecyclerView.AbstractC0169o oVar, GridLayoutManager.AbstractC0142c cVar) {
            this.f8768c = oVar;
            this.f8769d = cVar;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0142c
        /* renamed from: c */
        public int mo8734c(int i) {
            int itemViewType = BaseQuickAdapter.this.getItemViewType(i);
            if (itemViewType == 268435729) {
                Objects.requireNonNull(BaseQuickAdapter.this);
            }
            if (itemViewType == 268436275) {
                Objects.requireNonNull(BaseQuickAdapter.this);
            }
            BaseQuickAdapter bVar = BaseQuickAdapter.this;
            if (bVar.f8759h == null) {
                if (bVar.mo8733l(itemViewType)) {
                    return ((GridLayoutManager) this.f8768c).f975b;
                }
                return this.f8769d.mo8734c(i);
            } else if (bVar.mo8733l(itemViewType)) {
                return ((GridLayoutManager) this.f8768c).f975b;
            } else {
                BaseQuickAdapter bVar2 = BaseQuickAdapter.this;
                GridSpanSizeLookup aVar = bVar2.f8759h;
                if (aVar != null) {
                    return aVar.mo8351a((GridLayoutManager) this.f8768c, itemViewType, i - (bVar2.m8739k() ? 1 : 0));
                }
                C5964j.m2148j();
                throw null;
            }
        }
    }

    public BaseQuickAdapter(int i, List<T> list) {
        this.f8767p = i;
        this.f8752a = list == null ? new ArrayList<>() : list;
        this.f8753b = true;
        this.f8755d = true;
        this.f8758g = -1;
        if (this instanceof AbstractC0809c) {
            C5964j.m2152f(this, "baseQuickAdapter");
            C5964j.m2152f(this, "baseQuickAdapter");
            this.f8762k = new LoadMoreModule(this);
        }
        this.f8765n = new LinkedHashSet<>();
        this.f8766o = new LinkedHashSet<>();
    }

    /* renamed from: q */
    public static int m8736q(BaseQuickAdapter bVar, View view, int i, int i2, int i3, Object obj) {
        RecyclerView.C0174p pVar;
        int i4 = 0;
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = 1;
        }
        Objects.requireNonNull(bVar);
        C5964j.m2152f(view, "view");
        LinearLayout linearLayout = bVar.f8756e;
        if (linearLayout == null || linearLayout.getChildCount() <= i) {
            C5964j.m2152f(view, "view");
            if (bVar.f8756e == null) {
                LinearLayout linearLayout2 = new LinearLayout(view.getContext());
                bVar.f8756e = linearLayout2;
                linearLayout2.setOrientation(i2);
                LinearLayout linearLayout3 = bVar.f8756e;
                if (linearLayout3 != null) {
                    if (i2 == 1) {
                        pVar = new RecyclerView.C0174p(-1, -2);
                    } else {
                        pVar = new RecyclerView.C0174p(-2, -1);
                    }
                    linearLayout3.setLayoutParams(pVar);
                } else {
                    C5964j.m2147k("mHeaderLayout");
                    throw null;
                }
            }
            LinearLayout linearLayout4 = bVar.f8756e;
            if (linearLayout4 != null) {
                int childCount = linearLayout4.getChildCount();
                if (i < 0 || i > childCount) {
                    i = childCount;
                }
                LinearLayout linearLayout5 = bVar.f8756e;
                if (linearLayout5 != null) {
                    linearLayout5.addView(view, i);
                    LinearLayout linearLayout6 = bVar.f8756e;
                    if (linearLayout6 == null) {
                        C5964j.m2147k("mHeaderLayout");
                        throw null;
                    } else if (linearLayout6.getChildCount() == 1) {
                        if (bVar.m8740j()) {
                            i4 = -1;
                        }
                        if (i4 != -1) {
                            bVar.notifyItemInserted(i4);
                        }
                    }
                } else {
                    C5964j.m2147k("mHeaderLayout");
                    throw null;
                }
            } else {
                C5964j.m2147k("mHeaderLayout");
                throw null;
            }
        } else {
            LinearLayout linearLayout7 = bVar.f8756e;
            if (linearLayout7 != null) {
                linearLayout7.removeViewAt(i);
                LinearLayout linearLayout8 = bVar.f8756e;
                if (linearLayout8 != null) {
                    linearLayout8.addView(view, i);
                } else {
                    C5964j.m2147k("mHeaderLayout");
                    throw null;
                }
            } else {
                C5964j.m2147k("mHeaderLayout");
                throw null;
            }
        }
        return i;
    }

    /* renamed from: a */
    public final void m8748a(int... iArr) {
        C5964j.m2152f(iArr, "viewIds");
        for (int i : iArr) {
            this.f8765n.add(Integer.valueOf(i));
        }
    }

    /* renamed from: b */
    public void m8747b(Collection<? extends T> collection) {
        C5964j.m2152f(collection, "newData");
        this.f8752a.addAll(collection);
        notifyItemRangeInserted((this.f8752a.size() - collection.size()) + (m8739k() ? 1 : 0), collection.size());
        if (this.f8752a.size() == collection.size()) {
            notifyDataSetChanged();
        }
    }

    /* renamed from: c */
    public abstract void mo51c(VH vh, T t);

    /* renamed from: d */
    public VH m8746d(View view) {
        VH vh;
        BaseViewHolder baseViewHolder;
        Class cls;
        C5964j.m2152f(view, "view");
        Class<?> cls2 = getClass();
        BaseViewHolder baseViewHolder2 = null;
        Class cls3 = null;
        while (true) {
            if (cls3 != null || cls2 == null) {
                break;
            }
            try {
                Type genericSuperclass = cls2.getGenericSuperclass();
                if (genericSuperclass instanceof ParameterizedType) {
                    Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                    C5964j.m2156b(actualTypeArguments, "type.actualTypeArguments");
                    for (Type type : actualTypeArguments) {
                        if (!(type instanceof Class)) {
                            if (type instanceof ParameterizedType) {
                                Type rawType = ((ParameterizedType) type).getRawType();
                                C5964j.m2156b(rawType, "temp.rawType");
                                if ((rawType instanceof Class) && BaseViewHolder.class.isAssignableFrom((Class) rawType)) {
                                    cls = (Class) rawType;
                                    cls3 = cls;
                                    break;
                                    break;
                                }
                            } else {
                                continue;
                            }
                        } else if (BaseViewHolder.class.isAssignableFrom((Class) type)) {
                            cls = (Class) type;
                            cls3 = cls;
                            break;
                        }
                    }
                }
            } catch (TypeNotPresentException e) {
                e.printStackTrace();
            } catch (GenericSignatureFormatError e2) {
                e2.printStackTrace();
            } catch (MalformedParameterizedTypeException e3) {
                e3.printStackTrace();
            }
            cls3 = null;
            cls2 = cls2.getSuperclass();
        }
        if (cls3 == null) {
            vh = (VH) new BaseViewHolder(view);
        } else {
            try {
                if (!cls3.isMemberClass() || Modifier.isStatic(cls3.getModifiers())) {
                    Constructor<T> declaredConstructor = cls3.getDeclaredConstructor(View.class);
                    C5964j.m2156b(declaredConstructor, "z.getDeclaredConstructor(View::class.java)");
                    declaredConstructor.setAccessible(true);
                    T newInstance = declaredConstructor.newInstance(view);
                    if (newInstance != null) {
                        baseViewHolder = (BaseViewHolder) newInstance;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type VH");
                    }
                } else {
                    Constructor<T> declaredConstructor2 = cls3.getDeclaredConstructor(getClass(), View.class);
                    C5964j.m2156b(declaredConstructor2, "z.getDeclaredConstructor…aClass, View::class.java)");
                    declaredConstructor2.setAccessible(true);
                    T newInstance2 = declaredConstructor2.newInstance(this, view);
                    if (newInstance2 != null) {
                        baseViewHolder = (BaseViewHolder) newInstance2;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type VH");
                    }
                }
                baseViewHolder2 = baseViewHolder;
            } catch (IllegalAccessException e4) {
                e4.printStackTrace();
            } catch (InstantiationException e5) {
                e5.printStackTrace();
            } catch (NoSuchMethodException e6) {
                e6.printStackTrace();
            } catch (InvocationTargetException e7) {
                e7.printStackTrace();
            }
            vh = (VH) baseViewHolder2;
        }
        return vh != null ? vh : (VH) new BaseViewHolder(view);
    }

    /* renamed from: e */
    public final Context m8745e() {
        Context context = this.f8763l;
        if (context != null) {
            return context;
        }
        C5964j.m2147k(UContent.f3484Q);
        throw null;
    }

    /* renamed from: f */
    public int mo8744f(int i) {
        return super.getItemViewType(i);
    }

    /* renamed from: g */
    public T m8743g(int i) {
        return this.f8752a.get(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        int i = 1;
        if (m8740j()) {
            return 1;
        }
        LoadMoreModule aVar = this.f8762k;
        if (aVar == null || !aVar.m9965d()) {
            i = 0;
        }
        return (m8739k() ? 1 : 0) + this.f8752a.size() + 0 + i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemViewType(int i) {
        if (m8740j()) {
            return (i == 0 || !(i == 1 || i == 2)) ? 268436821 : 268436275;
        }
        boolean k = m8739k();
        if (k && i == 0) {
            return 268435729;
        }
        if (k) {
            i--;
        }
        int size = this.f8752a.size();
        if (i < size) {
            return mo8744f(i);
        }
        return i - size < 0 ? 268436275 : 268436002;
    }

    /* renamed from: h */
    public T m8742h(int i) {
        List<T> list = this.f8752a;
        C5964j.m2153e(list, "<this>");
        if (i < 0 || i > C4211b.m5268c(list)) {
            return null;
        }
        return list.get(i);
    }

    /* renamed from: i */
    public final LoadMoreModule m8741i() {
        LoadMoreModule aVar = this.f8762k;
        if (aVar == null) {
            throw new IllegalStateException("Please first implements LoadMoreModule".toString());
        } else if (aVar != null) {
            return aVar;
        } else {
            C5964j.m2148j();
            throw null;
        }
    }

    /* renamed from: j */
    public final boolean m8740j() {
        FrameLayout frameLayout = this.f8757f;
        if (frameLayout != null) {
            if (frameLayout == null) {
                C5964j.m2147k("mEmptyLayout");
                throw null;
            } else if (frameLayout.getChildCount() != 0 && this.f8753b) {
                return this.f8752a.isEmpty();
            } else {
                return false;
            }
        }
        return false;
    }

    /* renamed from: k */
    public final boolean m8739k() {
        LinearLayout linearLayout = this.f8756e;
        if (linearLayout == null) {
            return false;
        }
        if (linearLayout != null) {
            return linearLayout.getChildCount() > 0;
        }
        C5964j.m2147k("mHeaderLayout");
        throw null;
    }

    /* renamed from: l */
    public boolean mo8733l(int i) {
        return i == 268436821 || i == 268435729 || i == 268436275 || i == 268436002;
    }

    /* renamed from: m */
    public void onBindViewHolder(VH vh, int i) {
        C5964j.m2152f(vh, "holder");
        LoadMoreModule aVar = this.f8762k;
        if (aVar != null) {
            aVar.m9968a(i);
        }
        switch (vh.getItemViewType()) {
            case 268435729:
            case 268436275:
            case 268436821:
                return;
            case 268436002:
                LoadMoreModule aVar2 = this.f8762k;
                if (aVar2 != null) {
                    aVar2.f5114e.m8206a(vh, aVar2.f5112c);
                    return;
                }
                return;
            default:
                mo51c(vh, m8743g(i - (m8739k() ? 1 : 0)));
                return;
        }
    }

    /* renamed from: n */
    public void onBindViewHolder(VH vh, int i, List<Object> list) {
        C5964j.m2152f(vh, "holder");
        C5964j.m2152f(list, "payloads");
        if (list.isEmpty()) {
            onBindViewHolder(vh, i);
            return;
        }
        LoadMoreModule aVar = this.f8762k;
        if (aVar != null) {
            aVar.m9968a(i);
        }
        switch (vh.getItemViewType()) {
            case 268435729:
            case 268436275:
            case 268436821:
                return;
            case 268436002:
                LoadMoreModule aVar2 = this.f8762k;
                if (aVar2 != null) {
                    aVar2.f5114e.m8206a(vh, aVar2.f5112c);
                    return;
                }
                return;
            default:
                m8743g(i - (m8739k() ? 1 : 0));
                C5964j.m2152f(vh, "holder");
                C5964j.m2152f(list, "payloads");
                return;
        }
    }

    /* renamed from: o */
    public VH mo8738o(ViewGroup viewGroup, int i) {
        C5964j.m2152f(viewGroup, "parent");
        int i2 = this.f8767p;
        C5964j.m2152f(viewGroup, "parent");
        return m8746d(C5708a.m2913U(viewGroup, i2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        C5964j.m2152f(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        new WeakReference(recyclerView);
        this.f8764m = recyclerView;
        Context context = recyclerView.getContext();
        C5964j.m2156b(context, "recyclerView.context");
        this.f8763l = context;
        RecyclerView.AbstractC0169o layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.f980g = new C1829a(layoutManager, gridLayoutManager.f980g);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public RecyclerView.AbstractC0155d0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        C5964j.m2152f(viewGroup, "parent");
        switch (i) {
            case 268435729:
                LinearLayout linearLayout = this.f8756e;
                if (linearLayout != null) {
                    ViewParent parent = linearLayout.getParent();
                    if (parent instanceof ViewGroup) {
                        ViewGroup viewGroup2 = (ViewGroup) parent;
                        LinearLayout linearLayout2 = this.f8756e;
                        if (linearLayout2 != null) {
                            viewGroup2.removeView(linearLayout2);
                        } else {
                            C5964j.m2147k("mHeaderLayout");
                            throw null;
                        }
                    }
                    LinearLayout linearLayout3 = this.f8756e;
                    if (linearLayout3 != null) {
                        return m8746d(linearLayout3);
                    }
                    C5964j.m2147k("mHeaderLayout");
                    throw null;
                }
                C5964j.m2147k("mHeaderLayout");
                throw null;
            case 268436002:
                LoadMoreModule aVar = this.f8762k;
                if (aVar != null) {
                    VH d = m8746d(aVar.f5114e.mo8200f(viewGroup));
                    LoadMoreModule aVar2 = this.f8762k;
                    if (aVar2 != null) {
                        C5964j.m2152f(d, "viewHolder");
                        d.itemView.setOnClickListener(new View$OnClickListenerC0808b(aVar2));
                        return d;
                    }
                    C5964j.m2148j();
                    throw null;
                }
                C5964j.m2148j();
                throw null;
            case 268436275:
                C5964j.m2147k("mFooterLayout");
                throw null;
            case 268436821:
                FrameLayout frameLayout = this.f8757f;
                if (frameLayout != null) {
                    ViewParent parent2 = frameLayout.getParent();
                    if (parent2 instanceof ViewGroup) {
                        ViewGroup viewGroup3 = (ViewGroup) parent2;
                        FrameLayout frameLayout2 = this.f8757f;
                        if (frameLayout2 != null) {
                            viewGroup3.removeView(frameLayout2);
                        } else {
                            C5964j.m2147k("mEmptyLayout");
                            throw null;
                        }
                    }
                    FrameLayout frameLayout3 = this.f8757f;
                    if (frameLayout3 != null) {
                        return m8746d(frameLayout3);
                    }
                    C5964j.m2147k("mEmptyLayout");
                    throw null;
                }
                C5964j.m2147k("mEmptyLayout");
                throw null;
            default:
                VH o = mo8738o(viewGroup, i);
                C5964j.m2152f(o, "viewHolder");
                if (this.f8760i != null) {
                    o.itemView.setOnClickListener(new View$OnClickListenerC0979b(0, this, o));
                }
                if (this.f8761j != null) {
                    Iterator<Integer> it = this.f8765n.iterator();
                    while (it.hasNext()) {
                        Integer next = it.next();
                        View view = o.itemView;
                        C5964j.m2156b(next, "id");
                        View findViewById = view.findViewById(next.intValue());
                        if (findViewById != null) {
                            if (!findViewById.isClickable()) {
                                findViewById.setClickable(true);
                            }
                            findViewById.setOnClickListener(new View$OnClickListenerC0979b(1, this, o));
                        }
                    }
                }
                C5964j.m2152f(o, "viewHolder");
                return o;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        C5964j.m2152f(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.f8764m = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public void onViewAttachedToWindow(RecyclerView.AbstractC0155d0 d0Var) {
        BaseViewHolder baseViewHolder = (BaseViewHolder) d0Var;
        C5964j.m2152f(baseViewHolder, "holder");
        super.onViewAttachedToWindow(baseViewHolder);
        if (mo8733l(baseViewHolder.getItemViewType())) {
            C5964j.m2152f(baseViewHolder, "holder");
            View view = baseViewHolder.itemView;
            C5964j.m2156b(view, "holder.itemView");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof StaggeredGridLayoutManager.C0191c) {
                ((StaggeredGridLayoutManager.C0191c) layoutParams).f1098f = true;
            }
        } else if (this.f8754c) {
            if (!this.f8755d || baseViewHolder.getLayoutPosition() > this.f8758g) {
                View view2 = baseViewHolder.itemView;
                C5964j.m2156b(view2, "holder.itemView");
                C5964j.m2152f(view2, "view");
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f);
                C5964j.m2156b(ofFloat, "animator");
                ofFloat.setDuration(300L);
                ofFloat.setInterpolator(new LinearInterpolator());
                Animator[] animatorArr = {ofFloat};
                for (int i = 0; i < 1; i++) {
                    Animator animator = animatorArr[i];
                    baseViewHolder.getLayoutPosition();
                    C5964j.m2152f(animator, "anim");
                    animator.start();
                }
                this.f8758g = baseViewHolder.getLayoutPosition();
            }
        }
    }

    /* renamed from: p */
    public final void m8737p(View view) {
        boolean z;
        ViewGroup.LayoutParams layoutParams;
        C5964j.m2152f(view, "emptyView");
        int itemCount = getItemCount();
        if (this.f8757f == null) {
            FrameLayout frameLayout = new FrameLayout(view.getContext());
            this.f8757f = frameLayout;
            if (frameLayout != null) {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams = new ViewGroup.LayoutParams(layoutParams2.width, layoutParams2.height);
                } else {
                    layoutParams = new ViewGroup.LayoutParams(-1, -1);
                }
                frameLayout.setLayoutParams(layoutParams);
                z = true;
            } else {
                C5964j.m2147k("mEmptyLayout");
                throw null;
            }
        } else {
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            if (layoutParams3 != null) {
                FrameLayout frameLayout2 = this.f8757f;
                if (frameLayout2 != null) {
                    ViewGroup.LayoutParams layoutParams4 = frameLayout2.getLayoutParams();
                    layoutParams4.width = layoutParams3.width;
                    layoutParams4.height = layoutParams3.height;
                    FrameLayout frameLayout3 = this.f8757f;
                    if (frameLayout3 != null) {
                        frameLayout3.setLayoutParams(layoutParams4);
                    } else {
                        C5964j.m2147k("mEmptyLayout");
                        throw null;
                    }
                } else {
                    C5964j.m2147k("mEmptyLayout");
                    throw null;
                }
            }
            z = false;
        }
        FrameLayout frameLayout4 = this.f8757f;
        if (frameLayout4 != null) {
            frameLayout4.removeAllViews();
            FrameLayout frameLayout5 = this.f8757f;
            if (frameLayout5 != null) {
                frameLayout5.addView(view);
                this.f8753b = true;
                if (z && m8740j()) {
                    if (getItemCount() > itemCount) {
                        notifyItemInserted(0);
                    } else {
                        notifyDataSetChanged();
                    }
                }
            } else {
                C5964j.m2147k("mEmptyLayout");
                throw null;
            }
        } else {
            C5964j.m2147k("mEmptyLayout");
            throw null;
        }
    }

    /* renamed from: r */
    public void m8735r(Collection<? extends T> collection) {
        List<T> list = this.f8752a;
        boolean z = false;
        if (collection != list) {
            list.clear();
            if (collection == null || collection.isEmpty()) {
                z = true;
            }
            if (!z) {
                this.f8752a.addAll(collection);
            }
        } else {
            if (collection == null || collection.isEmpty()) {
                z = true;
            }
            if (!z) {
                ArrayList arrayList = new ArrayList(collection);
                this.f8752a.clear();
                this.f8752a.addAll(arrayList);
            } else {
                this.f8752a.clear();
            }
        }
        LoadMoreModule aVar = this.f8762k;
        if (!(aVar == null || aVar.f5110a == null)) {
            aVar.m9960i(true);
            aVar.f5112c = EnumC2355b.Complete;
        }
        this.f8758g = -1;
        notifyDataSetChanged();
        LoadMoreModule aVar2 = this.f8762k;
        if (aVar2 != null) {
            aVar2.m9967b();
        }
    }
}
