package com.chad.library.adapter.base;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.IdRes;
import androidx.annotation.IntRange;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2012ws;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.exoplayer2.util.oOO00;
import com.google.android.exoplayer2.util.oOO000o;
import com.google.android.exoplayer2.util.oOO00O0;
import com.google.android.exoplayer2.util.oOO0O0;
import com.google.android.exoplayer2.util.oOO0O000;
import com.google.android.exoplayer2.util.oOO0Oo00;
import com.google.android.exoplayer2.util.oOO0OoO0;
import com.google.android.exoplayer2.util.oOOO000o;
import com.google.android.exoplayer2.util.oOOO0OOO;
import com.google.android.exoplayer2.util.oOOOOo0O;
import com.google.android.exoplayer2.util.oOOOoo00;
import com.google.android.exoplayer2.util.oOOo0000;
import com.google.android.exoplayer2.util.oo000000;
import com.google.android.exoplayer2.util.ooooO0O0;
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

/* loaded from: classes3.dex */
public abstract class BaseQuickAdapter<T, VH extends BaseViewHolder> extends RecyclerView.Adapter<VH> implements oOO000o {
    public oOO00O0 OooO;
    public List<T> OooO00o;
    public boolean OooO0O0;
    public boolean OooO0OO;
    public boolean OooO0Oo;
    public boolean OooO0o;
    public boolean OooO0o0;
    public boolean OooO0oO;
    public boolean OooO0oo;
    public LinearLayout OooOO0;
    public LinearLayout OooOO0O;
    public FrameLayout OooOO0o;
    public oOO0Oo00 OooOOO;
    public int OooOOO0;
    public oOO OooOOOO;
    public oOOO000o OooOOOo;
    public ooooO0O0 OooOOo;
    public oOO0OoO0 OooOOo0;
    public oOOOOo0O OooOOoo;
    public final LinkedHashSet<Integer> OooOo;
    public oOOOoo00 OooOo0;
    public oOOO0OOO OooOo00;
    public Context OooOo0O;
    public RecyclerView OooOo0o;
    public final int OooOoO;
    public final LinkedHashSet<Integer> OooOoO0;

    /* loaded from: classes3.dex */
    public static final class OooO00o implements View.OnClickListener {
        public final /* synthetic */ BaseViewHolder OooO0o0;

        public OooO00o(BaseViewHolder baseViewHolder) {
            this.OooO0o0 = baseViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int adapterPosition = this.OooO0o0.getAdapterPosition();
            if (adapterPosition != -1) {
                int OooOo = adapterPosition - BaseQuickAdapter.this.OooOo();
                BaseQuickAdapter baseQuickAdapter = BaseQuickAdapter.this;
                C1907tw.OooO0O0(view, WebvttCueParser.TAG_VOICE);
                baseQuickAdapter.OooooOO(view, OooOo);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class OooO0O0 implements View.OnLongClickListener {
        public final /* synthetic */ BaseViewHolder OooO0o0;

        public OooO0O0(BaseViewHolder baseViewHolder) {
            this.OooO0o0 = baseViewHolder;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            int adapterPosition = this.OooO0o0.getAdapterPosition();
            if (adapterPosition == -1) {
                return false;
            }
            int OooOo = adapterPosition - BaseQuickAdapter.this.OooOo();
            BaseQuickAdapter baseQuickAdapter = BaseQuickAdapter.this;
            C1907tw.OooO0O0(view, WebvttCueParser.TAG_VOICE);
            return baseQuickAdapter.Oooooo0(view, OooOo);
        }
    }

    /* loaded from: classes3.dex */
    public static final class OooO0OO implements View.OnClickListener {
        public final /* synthetic */ BaseViewHolder OooO0o0;

        public OooO0OO(BaseViewHolder baseViewHolder) {
            this.OooO0o0 = baseViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int adapterPosition = this.OooO0o0.getAdapterPosition();
            if (adapterPosition != -1) {
                int OooOo = adapterPosition - BaseQuickAdapter.this.OooOo();
                BaseQuickAdapter baseQuickAdapter = BaseQuickAdapter.this;
                C1907tw.OooO0O0(view, WebvttCueParser.TAG_VOICE);
                baseQuickAdapter.Ooooo00(view, OooOo);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class OooO0o implements View.OnLongClickListener {
        public final /* synthetic */ BaseViewHolder OooO0o0;

        public OooO0o(BaseViewHolder baseViewHolder) {
            this.OooO0o0 = baseViewHolder;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            int adapterPosition = this.OooO0o0.getAdapterPosition();
            if (adapterPosition == -1) {
                return false;
            }
            int OooOo = adapterPosition - BaseQuickAdapter.this.OooOo();
            BaseQuickAdapter baseQuickAdapter = BaseQuickAdapter.this;
            C1907tw.OooO0O0(view, WebvttCueParser.TAG_VOICE);
            return baseQuickAdapter.OooooO0(view, OooOo);
        }
    }

    public /* synthetic */ BaseQuickAdapter(int i, List list, int i2, C1728ow owVar) {
        this(i, (i2 & 2) != 0 ? null : list);
    }

    public static /* synthetic */ int OooO0o(BaseQuickAdapter baseQuickAdapter, View view, int i, int i2, int i3, Object obj) {
        if (obj == null) {
            if ((i3 & 2) != 0) {
                i = -1;
            }
            if ((i3 & 4) != 0) {
                i2 = 1;
            }
            return baseQuickAdapter.OooO0o0(view, i, i2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addHeaderView");
    }

    public static /* synthetic */ int OoooOoO(BaseQuickAdapter baseQuickAdapter, View view, int i, int i2, int i3, Object obj) {
        if (obj == null) {
            if ((i3 & 2) != 0) {
                i = 0;
            }
            if ((i3 & 4) != 0) {
                i2 = 1;
            }
            return baseQuickAdapter.OoooOo0(view, i, i2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setHeaderView");
    }

    public final void OooO() {
        if (this instanceof oOOo0000) {
            this.OooOo0 = OooO0oO(this);
        }
    }

    public final void OooO0O0(RecyclerView.ViewHolder viewHolder) {
        if (!this.OooO0oO) {
            return;
        }
        if (!this.OooO0oo || viewHolder.getLayoutPosition() > this.OooOOO0) {
            oOO00O0 ooo00o0 = this.OooO;
            if (ooo00o0 == null) {
                ooo00o0 = new oOO00(0.0f, 1, null);
            }
            View view = viewHolder.itemView;
            C1907tw.OooO0O0(view, "holder.itemView");
            for (Animator animator : ooo00o0.OooO00o(view)) {
                Oooooo(animator, viewHolder.getLayoutPosition());
            }
            this.OooOOO0 = viewHolder.getLayoutPosition();
        }
    }

    public final void OooO0OO(@IdRes int... iArr) {
        C1907tw.OooO0o(iArr, "viewIds");
        for (int i : iArr) {
            this.OooOo.add(Integer.valueOf(i));
        }
    }

    public void OooO0Oo(@NonNull Collection<? extends T> collection) {
        C1907tw.OooO0o(collection, "newData");
        this.OooO00o.addAll(collection);
        notifyItemRangeInserted((this.OooO00o.size() - collection.size()) + OooOo(), collection.size());
        OooOO0(collection.size());
    }

    public final int OooO0o0(View view, int i, int i2) {
        int OooOoO;
        RecyclerView.LayoutParams layoutParams;
        C1907tw.OooO0o(view, "view");
        if (this.OooOO0 == null) {
            LinearLayout linearLayout = new LinearLayout(view.getContext());
            this.OooOO0 = linearLayout;
            if (linearLayout != null) {
                linearLayout.setOrientation(i2);
                LinearLayout linearLayout2 = this.OooOO0;
                if (linearLayout2 != null) {
                    if (i2 == 1) {
                        layoutParams = new RecyclerView.LayoutParams(-1, -2);
                    } else {
                        layoutParams = new RecyclerView.LayoutParams(-2, -1);
                    }
                    linearLayout2.setLayoutParams(layoutParams);
                } else {
                    C1907tw.OooOo00("mHeaderLayout");
                    throw null;
                }
            } else {
                C1907tw.OooOo00("mHeaderLayout");
                throw null;
            }
        }
        LinearLayout linearLayout3 = this.OooOO0;
        if (linearLayout3 != null) {
            int childCount = linearLayout3.getChildCount();
            if (i < 0 || i > childCount) {
                i = childCount;
            }
            LinearLayout linearLayout4 = this.OooOO0;
            if (linearLayout4 != null) {
                linearLayout4.addView(view, i);
                LinearLayout linearLayout5 = this.OooOO0;
                if (linearLayout5 != null) {
                    if (linearLayout5.getChildCount() == 1 && (OooOoO = OooOoO()) != -1) {
                        notifyItemInserted(OooOoO);
                    }
                    return i;
                }
                C1907tw.OooOo00("mHeaderLayout");
                throw null;
            }
            C1907tw.OooOo00("mHeaderLayout");
            throw null;
        }
        C1907tw.OooOo00("mHeaderLayout");
        throw null;
    }

    public oOOOoo00 OooO0oO(BaseQuickAdapter<?, ?> baseQuickAdapter) {
        C1907tw.OooO0o(baseQuickAdapter, "baseQuickAdapter");
        return oOO000o.OooO00o.OooO00o(this, baseQuickAdapter);
    }

    public void OooO0oo(VH vh, int i) {
        C1907tw.OooO0o(vh, "viewHolder");
        if (this.OooOOOO != null) {
            vh.itemView.setOnClickListener(new OooO00o(vh));
        }
        if (this.OooOOOo != null) {
            vh.itemView.setOnLongClickListener(new OooO0O0(vh));
        }
        if (this.OooOOo0 != null) {
            Iterator<Integer> it = OooOOOo().iterator();
            while (it.hasNext()) {
                Integer next = it.next();
                View view = vh.itemView;
                C1907tw.OooO0O0(next, "id");
                View findViewById = view.findViewById(next.intValue());
                if (findViewById != null) {
                    if (!findViewById.isClickable()) {
                        findViewById.setClickable(true);
                    }
                    findViewById.setOnClickListener(new OooO0OO(vh));
                }
            }
        }
        if (this.OooOOo != null) {
            Iterator<Integer> it2 = OooOOo0().iterator();
            while (it2.hasNext()) {
                Integer next2 = it2.next();
                View view2 = vh.itemView;
                C1907tw.OooO0O0(next2, "id");
                View findViewById2 = view2.findViewById(next2.intValue());
                if (findViewById2 != null) {
                    if (!findViewById2.isLongClickable()) {
                        findViewById2.setLongClickable(true);
                    }
                    findViewById2.setOnLongClickListener(new OooO0o(vh));
                }
            }
        }
    }

    public final void OooOO0(int i) {
        if (this.OooO00o.size() == i) {
            notifyDataSetChanged();
        }
    }

    public abstract void OooOO0O(VH vh, T t);

    public void OooOO0o(VH vh, T t, List<? extends Object> list) {
        C1907tw.OooO0o(vh, "holder");
        C1907tw.OooO0o(list, "payloads");
    }

    public VH OooOOO(View view) {
        VH vh;
        C1907tw.OooO0o(view, "view");
        Class<?> cls = null;
        for (Class<?> cls2 = getClass(); cls == null && cls2 != null; cls2 = cls2.getSuperclass()) {
            cls = OooOoOO(cls2);
        }
        if (cls == null) {
            vh = (VH) new BaseViewHolder(view);
        } else {
            vh = OooOOO0(cls, view);
        }
        return vh != null ? vh : (VH) new BaseViewHolder(view);
    }

    public final VH OooOOO0(Class<?> cls, View view) {
        try {
            if (!cls.isMemberClass() || Modifier.isStatic(cls.getModifiers())) {
                Constructor<?> declaredConstructor = cls.getDeclaredConstructor(View.class);
                C1907tw.OooO0O0(declaredConstructor, "z.getDeclaredConstructor(View::class.java)");
                declaredConstructor.setAccessible(true);
                Object newInstance = declaredConstructor.newInstance(view);
                if (newInstance != null) {
                    return (VH) newInstance;
                }
                throw new C2012ws("null cannot be cast to non-null type VH");
            }
            Constructor<?> declaredConstructor2 = cls.getDeclaredConstructor(getClass(), View.class);
            C1907tw.OooO0O0(declaredConstructor2, "z.getDeclaredConstructor…aClass, View::class.java)");
            declaredConstructor2.setAccessible(true);
            Object newInstance2 = declaredConstructor2.newInstance(this, view);
            if (newInstance2 != null) {
                return (VH) newInstance2;
            }
            throw new C2012ws("null cannot be cast to non-null type VH");
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (InstantiationException e2) {
            e2.printStackTrace();
            return null;
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
            return null;
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    public VH OooOOOO(ViewGroup viewGroup, @LayoutRes int i) {
        C1907tw.OooO0o(viewGroup, "parent");
        return OooOOO(oo000000.OooO00o(viewGroup, i));
    }

    public final LinkedHashSet<Integer> OooOOOo() {
        return this.OooOo;
    }

    public final Context OooOOo() {
        Context context = this.OooOo0O;
        if (context != null) {
            return context;
        }
        C1907tw.OooOo00("context");
        throw null;
    }

    public final LinkedHashSet<Integer> OooOOo0() {
        return this.OooOoO0;
    }

    public final List<T> OooOOoo() {
        return this.OooO00o;
    }

    public final int OooOo() {
        return Oooo0o() ? 1 : 0;
    }

    public int OooOo0(int i) {
        return super.getItemViewType(i);
    }

    public int OooOo00() {
        return this.OooO00o.size();
    }

    public final int OooOo0O() {
        return Oooo0o0() ? 1 : 0;
    }

    public final boolean OooOo0o() {
        return this.OooO0o;
    }

    public final int OooOoO() {
        return (!Oooo0OO() || this.OooO0O0) ? 0 : -1;
    }

    public final boolean OooOoO0() {
        return this.OooO0o0;
    }

    public final Class<?> OooOoOO(Class<?> cls) {
        try {
            Type genericSuperclass = cls.getGenericSuperclass();
            if (!(genericSuperclass instanceof ParameterizedType)) {
                return null;
            }
            Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
            C1907tw.OooO0O0(actualTypeArguments, "type.actualTypeArguments");
            for (Type type : actualTypeArguments) {
                if (type instanceof Class) {
                    if (BaseViewHolder.class.isAssignableFrom((Class) type)) {
                        return (Class) type;
                    }
                } else if (type instanceof ParameterizedType) {
                    Type rawType = ((ParameterizedType) type).getRawType();
                    C1907tw.OooO0O0(rawType, "temp.rawType");
                    if ((rawType instanceof Class) && BaseViewHolder.class.isAssignableFrom((Class) rawType)) {
                        return (Class) rawType;
                    }
                } else {
                    continue;
                }
            }
            return null;
        } catch (TypeNotPresentException e) {
            e.printStackTrace();
            return null;
        } catch (GenericSignatureFormatError e2) {
            e2.printStackTrace();
            return null;
        } catch (MalformedParameterizedTypeException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public final oOOOoo00 OooOoo() {
        return this.OooOo0;
    }

    public final oOOOoo00 OooOoo0() {
        oOOOoo00 oooooo00 = this.OooOo0;
        if (oooooo00 == null) {
            throw new IllegalStateException("Please first implements LoadMoreModule".toString());
        } else if (oooooo00 != null) {
            return oooooo00;
        } else {
            C1907tw.OooOOO();
            throw null;
        }
    }

    public final RecyclerView OooOooO() {
        return this.OooOo0o;
    }

    public final oOO0OoO0 OooOooo() {
        return this.OooOOo0;
    }

    /* renamed from: Oooo */
    public void onBindViewHolder(VH vh, int i, List<Object> list) {
        C1907tw.OooO0o(vh, "holder");
        C1907tw.OooO0o(list, "payloads");
        if (list.isEmpty()) {
            onBindViewHolder(vh, i);
            return;
        }
        oOOOOo0O oooooo0o = this.OooOOoo;
        if (oooooo0o != null) {
            oooooo0o.OooO00o(i);
        }
        oOOOoo00 oooooo00 = this.OooOo0;
        if (oooooo00 != null) {
            oooooo00.OooO0o(i);
        }
        switch (vh.getItemViewType()) {
            case 268435729:
            case 268436275:
            case 268436821:
                return;
            case 268436002:
                oOOOoo00 oooooo002 = this.OooOo0;
                if (oooooo002 != null) {
                    oooooo002.OooOO0().OooO00o(vh, i, oooooo002.OooO());
                    return;
                }
                return;
            default:
                OooOO0o(vh, getItem(i - OooOo()), list);
                return;
        }
    }

    public final RecyclerView Oooo0() {
        RecyclerView recyclerView = this.OooOo0o;
        if (recyclerView == null) {
            throw new IllegalStateException("Please get it after onAttachedToRecyclerView()".toString());
        } else if (recyclerView != null) {
            return recyclerView;
        } else {
            C1907tw.OooOOO();
            throw null;
        }
    }

    public final ooooO0O0 Oooo000() {
        return this.OooOOo;
    }

    public final oOO Oooo00O() {
        return this.OooOOOO;
    }

    public final oOOO000o Oooo00o() {
        return this.OooOOOo;
    }

    public final View Oooo0O0(int i, @IdRes int i2) {
        BaseViewHolder baseViewHolder;
        RecyclerView recyclerView = this.OooOo0o;
        if (recyclerView == null || (baseViewHolder = (BaseViewHolder) recyclerView.findViewHolderForLayoutPosition(i)) == null) {
            return null;
        }
        return baseViewHolder.getViewOrNull(i2);
    }

    public final boolean Oooo0OO() {
        FrameLayout frameLayout = this.OooOO0o;
        if (frameLayout != null) {
            if (frameLayout == null) {
                C1907tw.OooOo00("mEmptyLayout");
                throw null;
            } else if (frameLayout.getChildCount() != 0 && this.OooO0Oo) {
                return this.OooO00o.isEmpty();
            } else {
                return false;
            }
        }
        return false;
    }

    public final boolean Oooo0o() {
        LinearLayout linearLayout = this.OooOO0;
        if (linearLayout == null) {
            return false;
        }
        if (linearLayout != null) {
            return linearLayout.getChildCount() > 0;
        }
        C1907tw.OooOo00("mHeaderLayout");
        throw null;
    }

    public final boolean Oooo0o0() {
        LinearLayout linearLayout = this.OooOO0O;
        if (linearLayout == null) {
            return false;
        }
        if (linearLayout != null) {
            return linearLayout.getChildCount() > 0;
        }
        C1907tw.OooOo00("mFooterLayout");
        throw null;
    }

    public boolean Oooo0oO(int i) {
        return i == 268436821 || i == 268435729 || i == 268436275 || i == 268436002;
    }

    /* renamed from: Oooo0oo */
    public void onBindViewHolder(VH vh, int i) {
        C1907tw.OooO0o(vh, "holder");
        oOOOOo0O oooooo0o = this.OooOOoo;
        if (oooooo0o != null) {
            oooooo0o.OooO00o(i);
        }
        oOOOoo00 oooooo00 = this.OooOo0;
        if (oooooo00 != null) {
            oooooo00.OooO0o(i);
        }
        switch (vh.getItemViewType()) {
            case 268435729:
            case 268436275:
            case 268436821:
                return;
            case 268436002:
                oOOOoo00 oooooo002 = this.OooOo0;
                if (oooooo002 != null) {
                    oooooo002.OooOO0().OooO00o(vh, i, oooooo002.OooO());
                    return;
                }
                return;
            default:
                OooOO0O(vh, getItem(i - OooOo()));
                return;
        }
    }

    /* renamed from: OoooO */
    public void onViewAttachedToWindow(VH vh) {
        C1907tw.OooO0o(vh, "holder");
        super.onViewAttachedToWindow(vh);
        if (Oooo0oO(vh.getItemViewType())) {
            OoooOOo(vh);
        } else {
            OooO0O0(vh);
        }
    }

    /* renamed from: OoooO0 */
    public VH onCreateViewHolder(ViewGroup viewGroup, int i) {
        C1907tw.OooO0o(viewGroup, "parent");
        switch (i) {
            case 268435729:
                LinearLayout linearLayout = this.OooOO0;
                if (linearLayout != null) {
                    ViewParent parent = linearLayout.getParent();
                    if (parent instanceof ViewGroup) {
                        ViewGroup viewGroup2 = (ViewGroup) parent;
                        LinearLayout linearLayout2 = this.OooOO0;
                        if (linearLayout2 != null) {
                            viewGroup2.removeView(linearLayout2);
                        } else {
                            C1907tw.OooOo00("mHeaderLayout");
                            throw null;
                        }
                    }
                    LinearLayout linearLayout3 = this.OooOO0;
                    if (linearLayout3 != null) {
                        return OooOOO(linearLayout3);
                    }
                    C1907tw.OooOo00("mHeaderLayout");
                    throw null;
                }
                C1907tw.OooOo00("mHeaderLayout");
                throw null;
            case 268436002:
                oOOOoo00 oooooo00 = this.OooOo0;
                if (oooooo00 != null) {
                    VH OooOOO = OooOOO(oooooo00.OooOO0().OooO0o(viewGroup));
                    oOOOoo00 oooooo002 = this.OooOo0;
                    if (oooooo002 != null) {
                        oooooo002.OooOo(OooOOO);
                        return OooOOO;
                    }
                    C1907tw.OooOOO();
                    throw null;
                }
                C1907tw.OooOOO();
                throw null;
            case 268436275:
                LinearLayout linearLayout4 = this.OooOO0O;
                if (linearLayout4 != null) {
                    ViewParent parent2 = linearLayout4.getParent();
                    if (parent2 instanceof ViewGroup) {
                        ViewGroup viewGroup3 = (ViewGroup) parent2;
                        LinearLayout linearLayout5 = this.OooOO0O;
                        if (linearLayout5 != null) {
                            viewGroup3.removeView(linearLayout5);
                        } else {
                            C1907tw.OooOo00("mFooterLayout");
                            throw null;
                        }
                    }
                    LinearLayout linearLayout6 = this.OooOO0O;
                    if (linearLayout6 != null) {
                        return OooOOO(linearLayout6);
                    }
                    C1907tw.OooOo00("mFooterLayout");
                    throw null;
                }
                C1907tw.OooOo00("mFooterLayout");
                throw null;
            case 268436821:
                FrameLayout frameLayout = this.OooOO0o;
                if (frameLayout != null) {
                    ViewParent parent3 = frameLayout.getParent();
                    if (parent3 instanceof ViewGroup) {
                        ViewGroup viewGroup4 = (ViewGroup) parent3;
                        FrameLayout frameLayout2 = this.OooOO0o;
                        if (frameLayout2 != null) {
                            viewGroup4.removeView(frameLayout2);
                        } else {
                            C1907tw.OooOo00("mEmptyLayout");
                            throw null;
                        }
                    }
                    FrameLayout frameLayout3 = this.OooOO0o;
                    if (frameLayout3 != null) {
                        return OooOOO(frameLayout3);
                    }
                    C1907tw.OooOo00("mEmptyLayout");
                    throw null;
                }
                C1907tw.OooOo00("mEmptyLayout");
                throw null;
            default:
                VH OoooO00 = OoooO00(viewGroup, i);
                OooO0oo(OoooO00, i);
                oOOO0OOO oooo0ooo = this.OooOo00;
                if (oooo0ooo != null) {
                    oooo0ooo.OooO0OO(OoooO00);
                }
                OoooO0O(OoooO00, i);
                return OoooO00;
        }
    }

    public VH OoooO00(ViewGroup viewGroup, int i) {
        C1907tw.OooO0o(viewGroup, "parent");
        return OooOOOO(viewGroup, this.OooOoO);
    }

    public void OoooO0O(VH vh, int i) {
        C1907tw.OooO0o(vh, "viewHolder");
    }

    public final void OoooOO0() {
        if (Oooo0o()) {
            LinearLayout linearLayout = this.OooOO0;
            if (linearLayout != null) {
                linearLayout.removeAllViews();
                int OooOoO = OooOoO();
                if (OooOoO != -1) {
                    notifyItemRemoved(OooOoO);
                    return;
                }
                return;
            }
            C1907tw.OooOo00("mHeaderLayout");
            throw null;
        }
    }

    public final void OoooOOO(oOO0O0<T> ooo0o0) {
        C1907tw.OooO0o(ooo0o0, "config");
        new oOO0O000(this, ooo0o0);
    }

    public void OoooOOo(RecyclerView.ViewHolder viewHolder) {
        C1907tw.OooO0o(viewHolder, "holder");
        View view = viewHolder.itemView;
        C1907tw.OooO0O0(view, "holder.itemView");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
        }
    }

    public final int OoooOo0(View view, int i, int i2) {
        C1907tw.OooO0o(view, "view");
        LinearLayout linearLayout = this.OooOO0;
        if (linearLayout != null) {
            if (linearLayout == null) {
                C1907tw.OooOo00("mHeaderLayout");
                throw null;
            } else if (linearLayout.getChildCount() > i) {
                LinearLayout linearLayout2 = this.OooOO0;
                if (linearLayout2 != null) {
                    linearLayout2.removeViewAt(i);
                    LinearLayout linearLayout3 = this.OooOO0;
                    if (linearLayout3 != null) {
                        linearLayout3.addView(view, i);
                        return i;
                    }
                    C1907tw.OooOo00("mHeaderLayout");
                    throw null;
                }
                C1907tw.OooOo00("mHeaderLayout");
                throw null;
            }
        }
        return OooO0o0(view, i, i2);
    }

    public void OoooOoo(Collection<? extends T> collection) {
        List<T> list = this.OooO00o;
        boolean z = false;
        if (collection != list) {
            list.clear();
            if (collection == null || collection.isEmpty()) {
                z = true;
            }
            if (!z) {
                this.OooO00o.addAll(collection);
            }
        } else {
            if (collection == null || collection.isEmpty()) {
                z = true;
            }
            if (!z) {
                ArrayList arrayList = new ArrayList(collection);
                this.OooO00o.clear();
                this.OooO00o.addAll(arrayList);
            } else {
                this.OooO00o.clear();
            }
        }
        oOOOoo00 oooooo00 = this.OooOo0;
        if (oooooo00 != null) {
            oooooo00.OooOo0();
        }
        this.OooOOO0 = -1;
        notifyDataSetChanged();
        oOOOoo00 oooooo002 = this.OooOo0;
        if (oooooo002 != null) {
            oooooo002.OooO0oO();
        }
    }

    public void Ooooo00(View view, int i) {
        C1907tw.OooO0o(view, WebvttCueParser.TAG_VOICE);
        oOO0OoO0 ooo0ooo0 = this.OooOOo0;
        if (ooo0ooo0 != null) {
            ooo0ooo0.OooO00o(this, view, i);
        }
    }

    public void Ooooo0o(oOO0OoO0 ooo0ooo0) {
        this.OooOOo0 = ooo0ooo0;
    }

    public boolean OooooO0(View view, int i) {
        C1907tw.OooO0o(view, WebvttCueParser.TAG_VOICE);
        ooooO0O0 ooooo0o0 = this.OooOOo;
        if (ooooo0o0 != null) {
            return ooooo0o0.OooO00o(this, view, i);
        }
        return false;
    }

    public void OooooOO(View view, int i) {
        C1907tw.OooO0o(view, WebvttCueParser.TAG_VOICE);
        oOO ooo = this.OooOOOO;
        if (ooo != null) {
            ooo.OooO00o(this, view, i);
        }
    }

    public void OooooOo(oOO ooo) {
        this.OooOOOO = ooo;
    }

    public void Oooooo(Animator animator, int i) {
        C1907tw.OooO0o(animator, "anim");
        animator.start();
    }

    public boolean Oooooo0(View view, int i) {
        C1907tw.OooO0o(view, WebvttCueParser.TAG_VOICE);
        oOOO000o oooo000o = this.OooOOOo;
        if (oooo000o != null) {
            return oooo000o.OooO00o(this, view, i);
        }
        return false;
    }

    public T getItem(@IntRange(from = 0) int i) {
        return this.OooO00o.get(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        int i = 1;
        if (Oooo0OO()) {
            if (this.OooO0O0 && Oooo0o()) {
                i = 2;
            }
            return (!this.OooO0OO || !Oooo0o0()) ? i : i + 1;
        }
        oOOOoo00 oooooo00 = this.OooOo0;
        if (oooooo00 == null || !oooooo00.OooOOO0()) {
            i = 0;
        }
        return OooOo() + OooOo00() + OooOo0O() + i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return i;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (Oooo0OO()) {
            boolean z = this.OooO0O0 && Oooo0o();
            if (i != 0) {
                return i != 1 ? 268436275 : 268436275;
            }
            if (z) {
                return 268435729;
            }
            return 268436821;
        }
        boolean Oooo0o = Oooo0o();
        if (Oooo0o && i == 0) {
            return 268435729;
        }
        if (Oooo0o) {
            i--;
        }
        int size = this.OooO00o.size();
        if (i < size) {
            return OooOo0(i);
        }
        return i - size < Oooo0o0() ? 268436275 : 268436002;
    }

    public final void o000oOoO(DiffUtil.ItemCallback<T> itemCallback) {
        C1907tw.OooO0o(itemCallback, "diffCallback");
        OoooOOO(new oOO0O0.OooO00o(itemCallback).OooO00o());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        C1907tw.OooO0o(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        new WeakReference(recyclerView);
        this.OooOo0o = recyclerView;
        Context context = recyclerView.getContext();
        C1907tw.OooO0O0(context, "recyclerView.context");
        this.OooOo0O = context;
        oOOO0OOO oooo0ooo = this.OooOo00;
        if (oooo0ooo != null) {
            oooo0ooo.OooO00o(recyclerView);
        }
        final RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            final GridLayoutManager.SpanSizeLookup spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.chad.library.adapter.base.BaseQuickAdapter$onAttachedToRecyclerView$1
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public int getSpanSize(int i) {
                    oOO0Oo00 ooo0oo00;
                    oOO0Oo00 ooo0oo002;
                    int itemViewType = BaseQuickAdapter.this.getItemViewType(i);
                    if (itemViewType == 268435729 && BaseQuickAdapter.this.OooOoO0()) {
                        return 1;
                    }
                    if (itemViewType == 268436275 && BaseQuickAdapter.this.OooOo0o()) {
                        return 1;
                    }
                    ooo0oo00 = BaseQuickAdapter.this.OooOOO;
                    if (ooo0oo00 == null) {
                        return BaseQuickAdapter.this.Oooo0oO(itemViewType) ? ((GridLayoutManager) layoutManager).getSpanCount() : spanSizeLookup.getSpanSize(i);
                    }
                    if (BaseQuickAdapter.this.Oooo0oO(itemViewType)) {
                        return ((GridLayoutManager) layoutManager).getSpanCount();
                    }
                    ooo0oo002 = BaseQuickAdapter.this.OooOOO;
                    if (ooo0oo002 != null) {
                        return ooo0oo002.OooO00o((GridLayoutManager) layoutManager, itemViewType, i - BaseQuickAdapter.this.OooOo());
                    }
                    C1907tw.OooOOO();
                    throw null;
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        C1907tw.OooO0o(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.OooOo0o = null;
    }

    public BaseQuickAdapter(@LayoutRes int i, List<T> list) {
        this.OooOoO = i;
        this.OooO00o = list == null ? new ArrayList<>() : list;
        this.OooO0Oo = true;
        this.OooO0oo = true;
        this.OooOOO0 = -1;
        OooO();
        this.OooOo = new LinkedHashSet<>();
        this.OooOoO0 = new LinkedHashSet<>();
    }
}
