package com.slzhibo.library.utils.adapter.diff;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.p004v7.util.DiffUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class BaseQuickDiffCallback<T> extends DiffUtil.Callback {
    public List<T> newList;
    public List<T> oldList;

    public BaseQuickDiffCallback(@Nullable List<T> list) {
        this.newList = list == null ? new ArrayList<>() : list;
    }

    @Override // android.support.p004v7.util.DiffUtil.Callback
    public boolean areContentsTheSame(int i, int i2) {
        return areContentsTheSame(this.oldList.get(i), this.newList.get(i2));
    }

    public abstract boolean areContentsTheSame(@NonNull T t, @NonNull T t2);

    @Override // android.support.p004v7.util.DiffUtil.Callback
    public boolean areItemsTheSame(int i, int i2) {
        return areItemsTheSame(this.oldList.get(i), this.newList.get(i2));
    }

    public abstract boolean areItemsTheSame(@NonNull T t, @NonNull T t2);

    @Override // android.support.p004v7.util.DiffUtil.Callback
    @Nullable
    public Object getChangePayload(int i, int i2) {
        return getChangePayload(this.oldList.get(i), this.newList.get(i2));
    }

    @Nullable
    public Object getChangePayload(@NonNull T t, @NonNull T t2) {
        return null;
    }

    public List<T> getNewList() {
        return this.newList;
    }

    @Override // android.support.p004v7.util.DiffUtil.Callback
    public int getNewListSize() {
        return this.newList.size();
    }

    public List<T> getOldList() {
        return this.oldList;
    }

    @Override // android.support.p004v7.util.DiffUtil.Callback
    public int getOldListSize() {
        return this.oldList.size();
    }

    public void setOldList(@Nullable List<T> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.oldList = list;
    }
}
