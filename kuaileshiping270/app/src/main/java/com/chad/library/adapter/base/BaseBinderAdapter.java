package com.chad.library.adapter.base;

import android.annotation.SuppressLint;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2012ws;
import com.google.android.exoplayer2.util.oOO00OO;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes3.dex */
public class BaseBinderAdapter extends BaseQuickAdapter<Object, BaseViewHolder> {
    public final HashMap<Class<?>, DiffUtil.ItemCallback<Object>> OooOoOO;
    public final SparseArray<oOO00OO<Object, ?>> OooOoo;
    public final HashMap<Class<?>, Integer> OooOoo0;

    /* loaded from: classes3.dex */
    public static final class OooO implements View.OnLongClickListener {
        public final /* synthetic */ BaseViewHolder OooO0o0;

        public OooO(BaseViewHolder baseViewHolder) {
            this.OooO0o0 = baseViewHolder;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            int adapterPosition = this.OooO0o0.getAdapterPosition();
            if (adapterPosition == -1) {
                return false;
            }
            int OooOo = adapterPosition - BaseBinderAdapter.this.OooOo();
            oOO00OO<Object, BaseViewHolder> o00Oo0 = BaseBinderAdapter.this.o00Oo0(this.OooO0o0.getItemViewType());
            BaseViewHolder baseViewHolder = this.OooO0o0;
            C1907tw.OooO0O0(view, "it");
            return o00Oo0.OooOOOO(baseViewHolder, view, BaseBinderAdapter.this.OooOOoo().get(OooOo), OooOo);
        }
    }

    /* loaded from: classes3.dex */
    public final class OooO00o extends DiffUtil.ItemCallback<Object> {
        public OooO00o() {
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        @SuppressLint({"DiffUtilEquals"})
        public boolean areContentsTheSame(Object obj, Object obj2) {
            DiffUtil.ItemCallback itemCallback;
            C1907tw.OooO0o(obj, "oldItem");
            C1907tw.OooO0o(obj2, "newItem");
            if (!C1907tw.OooO00o(obj.getClass(), obj2.getClass()) || (itemCallback = (DiffUtil.ItemCallback) BaseBinderAdapter.this.OooOoOO.get(obj.getClass())) == null) {
                return true;
            }
            return itemCallback.areContentsTheSame(obj, obj2);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(Object obj, Object obj2) {
            DiffUtil.ItemCallback itemCallback;
            C1907tw.OooO0o(obj, "oldItem");
            C1907tw.OooO0o(obj2, "newItem");
            if (!C1907tw.OooO00o(obj.getClass(), obj2.getClass()) || (itemCallback = (DiffUtil.ItemCallback) BaseBinderAdapter.this.OooOoOO.get(obj.getClass())) == null) {
                return C1907tw.OooO00o(obj, obj2);
            }
            return itemCallback.areItemsTheSame(obj, obj2);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public Object getChangePayload(Object obj, Object obj2) {
            DiffUtil.ItemCallback itemCallback;
            C1907tw.OooO0o(obj, "oldItem");
            C1907tw.OooO0o(obj2, "newItem");
            if (!C1907tw.OooO00o(obj.getClass(), obj2.getClass()) || (itemCallback = (DiffUtil.ItemCallback) BaseBinderAdapter.this.OooOoOO.get(obj.getClass())) == null) {
                return null;
            }
            return itemCallback.getChangePayload(obj, obj2);
        }
    }

    /* loaded from: classes3.dex */
    public static final class OooO0O0 implements View.OnClickListener {
        public final /* synthetic */ oOO00OO OooO0o;
        public final /* synthetic */ BaseViewHolder OooO0o0;

        public OooO0O0(BaseViewHolder baseViewHolder, oOO00OO ooo00oo) {
            this.OooO0o0 = baseViewHolder;
            this.OooO0o = ooo00oo;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int adapterPosition = this.OooO0o0.getAdapterPosition();
            if (adapterPosition != -1) {
                int OooOo = adapterPosition - BaseBinderAdapter.this.OooOo();
                oOO00OO ooo00oo = this.OooO0o;
                BaseViewHolder baseViewHolder = this.OooO0o0;
                C1907tw.OooO0O0(view, WebvttCueParser.TAG_VOICE);
                ooo00oo.OooOO0(baseViewHolder, view, BaseBinderAdapter.this.OooOOoo().get(OooOo), OooOo);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class OooO0OO implements View.OnLongClickListener {
        public final /* synthetic */ oOO00OO OooO0o;
        public final /* synthetic */ BaseViewHolder OooO0o0;

        public OooO0OO(BaseViewHolder baseViewHolder, oOO00OO ooo00oo) {
            this.OooO0o0 = baseViewHolder;
            this.OooO0o = ooo00oo;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            int adapterPosition = this.OooO0o0.getAdapterPosition();
            if (adapterPosition == -1) {
                return false;
            }
            int OooOo = adapterPosition - BaseBinderAdapter.this.OooOo();
            oOO00OO ooo00oo = this.OooO0o;
            BaseViewHolder baseViewHolder = this.OooO0o0;
            C1907tw.OooO0O0(view, WebvttCueParser.TAG_VOICE);
            return ooo00oo.OooOO0O(baseViewHolder, view, BaseBinderAdapter.this.OooOOoo().get(OooOo), OooOo);
        }
    }

    /* loaded from: classes3.dex */
    public static final class OooO0o implements View.OnClickListener {
        public final /* synthetic */ BaseViewHolder OooO0o0;

        public OooO0o(BaseViewHolder baseViewHolder) {
            this.OooO0o0 = baseViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int adapterPosition = this.OooO0o0.getAdapterPosition();
            if (adapterPosition != -1) {
                int OooOo = adapterPosition - BaseBinderAdapter.this.OooOo();
                oOO00OO<Object, BaseViewHolder> o00Oo0 = BaseBinderAdapter.this.o00Oo0(this.OooO0o0.getItemViewType());
                BaseViewHolder baseViewHolder = this.OooO0o0;
                C1907tw.OooO0O0(view, "it");
                o00Oo0.OooOO0o(baseViewHolder, view, BaseBinderAdapter.this.OooOOoo().get(OooOo), OooOo);
            }
        }
    }

    public BaseBinderAdapter() {
        this(null, 1, null);
    }

    public BaseBinderAdapter(List<Object> list) {
        super(0, list);
        this.OooOoOO = new HashMap<>();
        this.OooOoo0 = new HashMap<>();
        this.OooOoo = new SparseArray<>();
        o000oOoO(new OooO00o());
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void OooO0oo(BaseViewHolder baseViewHolder, int i) {
        C1907tw.OooO0o(baseViewHolder, "viewHolder");
        super.OooO0oo(baseViewHolder, i);
        ooOO(baseViewHolder);
        o0OoOo0(baseViewHolder, i);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void OooOO0O(BaseViewHolder baseViewHolder, Object obj) {
        C1907tw.OooO0o(baseViewHolder, "holder");
        C1907tw.OooO0o(obj, "item");
        o00Oo0(baseViewHolder.getItemViewType()).OooO0O0(baseViewHolder, obj);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void OooOO0o(BaseViewHolder baseViewHolder, Object obj, List<? extends Object> list) {
        C1907tw.OooO0o(baseViewHolder, "holder");
        C1907tw.OooO0o(obj, "item");
        C1907tw.OooO0o(list, "payloads");
        o00Oo0(baseViewHolder.getItemViewType()).OooO0OO(baseViewHolder, obj, list);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public int OooOo0(int i) {
        return o00O0O(OooOOoo().get(i).getClass());
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: OoooO */
    public void onViewAttachedToWindow(BaseViewHolder baseViewHolder) {
        C1907tw.OooO0o(baseViewHolder, "holder");
        super.onViewAttachedToWindow(baseViewHolder);
        oOO00OO<Object, BaseViewHolder> o00Ooo = o00Ooo(baseViewHolder.getItemViewType());
        if (o00Ooo != null) {
            o00Ooo.OooOOOo(baseViewHolder);
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public BaseViewHolder OoooO00(ViewGroup viewGroup, int i) {
        C1907tw.OooO0o(viewGroup, "parent");
        oOO00OO<Object, BaseViewHolder> o00Oo0 = o00Oo0(i);
        o00Oo0.OooOOoo(OooOOo());
        return o00Oo0.OooOOO0(viewGroup, i);
    }

    public final <T> BaseBinderAdapter Ooooooo(Class<? extends T> cls, oOO00OO<T, ?> ooo00oo, DiffUtil.ItemCallback<T> itemCallback) {
        C1907tw.OooO0o(cls, "clazz");
        C1907tw.OooO0o(ooo00oo, "baseItemBinder");
        int size = this.OooOoo0.size() + 1;
        this.OooOoo0.put(cls, Integer.valueOf(size));
        this.OooOoo.append(size, ooo00oo);
        ooo00oo.OooOOo(this);
        if (itemCallback != null) {
            HashMap<Class<?>, DiffUtil.ItemCallback<Object>> hashMap = this.OooOoOO;
            if (itemCallback != null) {
                hashMap.put(cls, itemCallback);
            } else {
                throw new C2012ws("null cannot be cast to non-null type androidx.recyclerview.widget.DiffUtil.ItemCallback<kotlin.Any>");
            }
        }
        return this;
    }

    public final int o00O0O(Class<?> cls) {
        C1907tw.OooO0o(cls, "clazz");
        Integer num = this.OooOoo0.get(cls);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException(("findViewType: ViewType: " + cls + " Not Find!").toString());
    }

    public oOO00OO<Object, BaseViewHolder> o00Oo0(int i) {
        oOO00OO ooo00oo = this.OooOoo.get(i);
        if (ooo00oo != null) {
            return ooo00oo;
        }
        throw new IllegalStateException(("getItemBinder: viewType '" + i + "' no such Binder found，please use addItemBinder() first!").toString());
    }

    public oOO00OO<Object, BaseViewHolder> o00Ooo(int i) {
        oOO00OO ooo00oo = this.OooOoo.get(i);
        if (!(ooo00oo instanceof oOO00OO)) {
            return null;
        }
        return ooo00oo;
    }

    /* renamed from: o00o0O */
    public boolean onFailedToRecycleView(BaseViewHolder baseViewHolder) {
        C1907tw.OooO0o(baseViewHolder, "holder");
        oOO00OO<Object, BaseViewHolder> o00Ooo = o00Ooo(baseViewHolder.getItemViewType());
        if (o00Ooo != null) {
            return o00Ooo.OooOOO(baseViewHolder);
        }
        return false;
    }

    /* renamed from: o00ooo */
    public void onViewDetachedFromWindow(BaseViewHolder baseViewHolder) {
        C1907tw.OooO0o(baseViewHolder, "holder");
        super.onViewDetachedFromWindow(baseViewHolder);
        oOO00OO<Object, BaseViewHolder> o00Ooo = o00Ooo(baseViewHolder.getItemViewType());
        if (o00Ooo != null) {
            o00Ooo.OooOOo0(baseViewHolder);
        }
    }

    public void o0OoOo0(BaseViewHolder baseViewHolder, int i) {
        C1907tw.OooO0o(baseViewHolder, "viewHolder");
        if (OooOooo() == null) {
            oOO00OO<Object, BaseViewHolder> o00Oo0 = o00Oo0(i);
            for (Number number : o00Oo0.OooO0o0()) {
                View findViewById = baseViewHolder.itemView.findViewById(number.intValue());
                if (findViewById != null) {
                    if (!findViewById.isClickable()) {
                        findViewById.setClickable(true);
                    }
                    findViewById.setOnClickListener(new OooO0O0(baseViewHolder, o00Oo0));
                }
            }
        }
        if (Oooo000() == null) {
            oOO00OO<Object, BaseViewHolder> o00Oo02 = o00Oo0(i);
            for (Number number2 : o00Oo02.OooO0o()) {
                View findViewById2 = baseViewHolder.itemView.findViewById(number2.intValue());
                if (findViewById2 != null) {
                    if (!findViewById2.isLongClickable()) {
                        findViewById2.setLongClickable(true);
                    }
                    findViewById2.setOnLongClickListener(new OooO0OO(baseViewHolder, o00Oo02));
                }
            }
        }
    }

    public void ooOO(BaseViewHolder baseViewHolder) {
        C1907tw.OooO0o(baseViewHolder, "viewHolder");
        if (Oooo00O() == null) {
            baseViewHolder.itemView.setOnClickListener(new OooO0o(baseViewHolder));
        }
        if (Oooo00o() == null) {
            baseViewHolder.itemView.setOnLongClickListener(new OooO(baseViewHolder));
        }
    }

    public /* synthetic */ BaseBinderAdapter(List list, int i, C1728ow owVar) {
        this((i & 1) != 0 ? null : list);
    }
}
