package com.lxj.easyadapter;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J%\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0006H$¢\u0006\u0002\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/lxj/easyadapter/EasyAdapter;", "T", "Lcom/lxj/easyadapter/MultiItemTypeAdapter;", "data", "", "mLayoutId", "", "(Ljava/util/List;I)V", "getMLayoutId", "()I", "setMLayoutId", "(I)V", "bind", "", "holder", "Lcom/lxj/easyadapter/ViewHolder;", "t", "position", "(Lcom/lxj/easyadapter/ViewHolder;Ljava/lang/Object;I)V", "easy-adapter_release"}, k = 1, mv = {1, 1, 13})
public abstract class EasyAdapter<T> extends MultiItemTypeAdapter<T> {
    private int mLayoutId;

    protected abstract void bind(@NotNull ViewHolder viewHolder, T t, int i);

    public EasyAdapter(@NotNull List<? extends T> list, int i) {
        Intrinsics.checkParameterIsNotNull(list, "data");
        super(list);
        this.mLayoutId = i;
        addItemDelegate(new ItemDelegate<T>() {
            public boolean isThisType(T t, int i) {
                return true;
            }

            public int getLayoutId() {
                return this.getMLayoutId();
            }

            public void bind(@NotNull ViewHolder viewHolder, T t, int i) {
                Intrinsics.checkParameterIsNotNull(viewHolder, "holder");
                this.bind(viewHolder, t, i);
            }
        });
    }

    protected final int getMLayoutId() {
        return this.mLayoutId;
    }

    protected final void setMLayoutId(int i) {
        this.mLayoutId = i;
    }
}
