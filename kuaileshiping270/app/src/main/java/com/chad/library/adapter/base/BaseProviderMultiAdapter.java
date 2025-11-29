package com.chad.library.adapter.base;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.EnumC1724os;
import com.google.android.exoplayer2.util.oOo0o00;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class BaseProviderMultiAdapter<T> extends BaseQuickAdapter<T, BaseViewHolder> {
    public final AbstractC1615ls OooOoOO;

    /* loaded from: classes3.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<SparseArray<oOo0o00<T>>> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final SparseArray<oOo0o00<T>> invoke() {
            return new SparseArray<>();
        }
    }

    /* loaded from: classes3.dex */
    public static final class OooO00o implements View.OnClickListener {
        public final /* synthetic */ oOo0o00 OooO0o;
        public final /* synthetic */ BaseViewHolder OooO0o0;

        public OooO00o(BaseViewHolder baseViewHolder, oOo0o00 ooo0o00) {
            this.OooO0o0 = baseViewHolder;
            this.OooO0o = ooo0o00;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int adapterPosition = this.OooO0o0.getAdapterPosition();
            if (adapterPosition != -1) {
                int OooOo = adapterPosition - BaseProviderMultiAdapter.this.OooOo();
                oOo0o00 ooo0o00 = this.OooO0o;
                BaseViewHolder baseViewHolder = this.OooO0o0;
                C1907tw.OooO0O0(view, WebvttCueParser.TAG_VOICE);
                ooo0o00.OooO0oo(baseViewHolder, view, BaseProviderMultiAdapter.this.OooOOoo().get(OooOo), OooOo);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class OooO0O0 implements View.OnLongClickListener {
        public final /* synthetic */ oOo0o00 OooO0o;
        public final /* synthetic */ BaseViewHolder OooO0o0;

        public OooO0O0(BaseViewHolder baseViewHolder, oOo0o00 ooo0o00) {
            this.OooO0o0 = baseViewHolder;
            this.OooO0o = ooo0o00;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            int adapterPosition = this.OooO0o0.getAdapterPosition();
            if (adapterPosition == -1) {
                return false;
            }
            int OooOo = adapterPosition - BaseProviderMultiAdapter.this.OooOo();
            oOo0o00 ooo0o00 = this.OooO0o;
            BaseViewHolder baseViewHolder = this.OooO0o0;
            C1907tw.OooO0O0(view, WebvttCueParser.TAG_VOICE);
            return ooo0o00.OooO(baseViewHolder, view, BaseProviderMultiAdapter.this.OooOOoo().get(OooOo), OooOo);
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
                int OooOo = adapterPosition - BaseProviderMultiAdapter.this.OooOo();
                int itemViewType = this.OooO0o0.getItemViewType();
                BaseViewHolder baseViewHolder = this.OooO0o0;
                C1907tw.OooO0O0(view, "it");
                ((oOo0o00) BaseProviderMultiAdapter.this.o00Oo0().get(itemViewType)).OooOO0(baseViewHolder, view, BaseProviderMultiAdapter.this.OooOOoo().get(OooOo), OooOo);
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
            int OooOo = adapterPosition - BaseProviderMultiAdapter.this.OooOo();
            int itemViewType = this.OooO0o0.getItemViewType();
            BaseViewHolder baseViewHolder = this.OooO0o0;
            C1907tw.OooO0O0(view, "it");
            return ((oOo0o00) BaseProviderMultiAdapter.this.o00Oo0().get(itemViewType)).OooOO0o(baseViewHolder, view, BaseProviderMultiAdapter.this.OooOOoo().get(OooOo), OooOo);
        }
    }

    public BaseProviderMultiAdapter() {
        this(null, 1, null);
    }

    public /* synthetic */ BaseProviderMultiAdapter(List list, int i, C1728ow owVar) {
        this((i & 1) != 0 ? null : list);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void OooO0oo(BaseViewHolder baseViewHolder, int i) {
        C1907tw.OooO0o(baseViewHolder, "viewHolder");
        super.OooO0oo(baseViewHolder, i);
        o0OoOo0(baseViewHolder);
        Ooooooo(baseViewHolder, i);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void OooOO0O(BaseViewHolder baseViewHolder, T t) {
        C1907tw.OooO0o(baseViewHolder, "holder");
        oOo0o00<T> ooOO = ooOO(baseViewHolder.getItemViewType());
        if (ooOO != null) {
            ooOO.OooO00o(baseViewHolder, t);
        } else {
            C1907tw.OooOOO();
            throw null;
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void OooOO0o(BaseViewHolder baseViewHolder, T t, List<? extends Object> list) {
        C1907tw.OooO0o(baseViewHolder, "holder");
        C1907tw.OooO0o(list, "payloads");
        oOo0o00<T> ooOO = ooOO(baseViewHolder.getItemViewType());
        if (ooOO != null) {
            ooOO.OooO0O0(baseViewHolder, t, list);
        } else {
            C1907tw.OooOOO();
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public int OooOo0(int i) {
        return o00O0O(OooOOoo(), i);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: OoooO */
    public void onViewAttachedToWindow(BaseViewHolder baseViewHolder) {
        C1907tw.OooO0o(baseViewHolder, "holder");
        super.onViewAttachedToWindow(baseViewHolder);
        oOo0o00<T> ooOO = ooOO(baseViewHolder.getItemViewType());
        if (ooOO != null) {
            ooOO.OooOOO0(baseViewHolder);
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public BaseViewHolder OoooO00(ViewGroup viewGroup, int i) {
        C1907tw.OooO0o(viewGroup, "parent");
        oOo0o00<T> ooOO = ooOO(i);
        if (ooOO != null) {
            Context context = viewGroup.getContext();
            C1907tw.OooO0O0(context, "parent.context");
            ooOO.OooOOOo(context);
            BaseViewHolder OooOO0O = ooOO.OooOO0O(viewGroup, i);
            ooOO.OooOOOO(OooOO0O, i);
            return OooOO0O;
        }
        throw new IllegalStateException(("ViewType: " + i + " no such provider found，please use addItemProvider() first!").toString());
    }

    public void Ooooooo(BaseViewHolder baseViewHolder, int i) {
        oOo0o00<T> ooOO;
        C1907tw.OooO0o(baseViewHolder, "viewHolder");
        if (OooOooo() == null) {
            oOo0o00<T> ooOO2 = ooOO(i);
            if (ooOO2 != null) {
                for (Number number : ooOO2.OooO0OO()) {
                    View findViewById = baseViewHolder.itemView.findViewById(number.intValue());
                    if (findViewById != null) {
                        if (!findViewById.isClickable()) {
                            findViewById.setClickable(true);
                        }
                        findViewById.setOnClickListener(new OooO00o(baseViewHolder, ooOO2));
                    }
                }
            } else {
                return;
            }
        }
        if (Oooo000() == null && (ooOO = ooOO(i)) != null) {
            for (Number number2 : ooOO.OooO0Oo()) {
                View findViewById2 = baseViewHolder.itemView.findViewById(number2.intValue());
                if (findViewById2 != null) {
                    if (!findViewById2.isLongClickable()) {
                        findViewById2.setLongClickable(true);
                    }
                    findViewById2.setOnLongClickListener(new OooO0O0(baseViewHolder, ooOO));
                }
            }
        }
    }

    public abstract int o00O0O(List<? extends T> list, int i);

    public final SparseArray<oOo0o00<T>> o00Oo0() {
        return (SparseArray) this.OooOoOO.getValue();
    }

    /* renamed from: o00Ooo */
    public void onViewDetachedFromWindow(BaseViewHolder baseViewHolder) {
        C1907tw.OooO0o(baseViewHolder, "holder");
        super.onViewDetachedFromWindow(baseViewHolder);
        oOo0o00<T> ooOO = ooOO(baseViewHolder.getItemViewType());
        if (ooOO != null) {
            ooOO.OooOOO(baseViewHolder);
        }
    }

    public void o0OoOo0(BaseViewHolder baseViewHolder) {
        C1907tw.OooO0o(baseViewHolder, "viewHolder");
        if (Oooo00O() == null) {
            baseViewHolder.itemView.setOnClickListener(new OooO0OO(baseViewHolder));
        }
        if (Oooo00o() == null) {
            baseViewHolder.itemView.setOnLongClickListener(new OooO0o(baseViewHolder));
        }
    }

    public oOo0o00<T> ooOO(int i) {
        return o00Oo0().get(i);
    }

    public BaseProviderMultiAdapter(List<T> list) {
        super(0, list);
        this.OooOoOO = C1687ns.OooO00o(EnumC1724os.NONE, OooO.OooO0Oo);
    }
}
