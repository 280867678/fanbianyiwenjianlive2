package com.seven.movie.common.mvp.model.entity;

import com.seven.movie.commonservice.community.listener.EditListener;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000e\u001a\u00020\nR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, m104d2 = {"Lcom/seven/movie/common/mvp/model/entity/HEditNewBean;", "", "()V", "data", "Lcom/seven/movie/commonservice/community/listener/EditListener;", "getData", "()Lcom/seven/movie/commonservice/community/listener/EditListener;", "setData", "(Lcom/seven/movie/commonservice/community/listener/EditListener;)V", "isSelect", "", "()Z", "setSelect", "(Z)V", "isEnable", "Common_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class HEditNewBean {
    @Nullable
    private EditListener data;
    private boolean isSelect;

    public final boolean isSelect() {
        return this.isSelect;
    }

    public final void setSelect(boolean z) {
        this.isSelect = z;
    }

    @Nullable
    public final EditListener getData() {
        return this.data;
    }

    public final void setData(@Nullable EditListener editListener) {
        this.data = editListener;
    }

    public final boolean isEnable() {
        EditListener editListener = this.data;
        if (editListener != null) {
            return editListener.isEnable();
        }
        return false;
    }
}
