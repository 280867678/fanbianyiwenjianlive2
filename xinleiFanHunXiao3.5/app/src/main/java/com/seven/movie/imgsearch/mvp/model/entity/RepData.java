package com.seven.movie.imgsearch.mvp.model.entity;

import com.seven.movie.commonsdk.core.EventBusHub;
import com.slzhibo.library.utils.LogConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0017\u001a\u00020\u0018J\b\u0010\u0019\u001a\u00020\u0004H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, m104d2 = {"Lcom/seven/movie/imgsearch/mvp/model/entity/RepData;", "", "()V", "action", "", "getAction", "()Ljava/lang/String;", "setAction", "(Ljava/lang/String;)V", "data", "Lcom/seven/movie/imgsearch/mvp/model/entity/Actors;", "getData", "()Lcom/seven/movie/imgsearch/mvp/model/entity/Actors;", "setData", "(Lcom/seven/movie/imgsearch/mvp/model/entity/Actors;)V", EventBusHub.RED.MESSAGE, "getMessage", "setMessage", "success", "getSuccess", "()Ljava/lang/Object;", "setSuccess", "(Ljava/lang/Object;)V", LogConstants.IS_SUCCESS, "", "toString", "module_img_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes13.dex */
public final class RepData {
    @Nullable
    private String action;
    @Nullable
    private Actors data;
    @Nullable
    private String message;
    @NotNull
    private Object success = false;

    @NotNull
    public final Object getSuccess() {
        return this.success;
    }

    public final void setSuccess(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<set-?>");
        this.success = obj;
    }

    @Nullable
    public final String getAction() {
        return this.action;
    }

    public final void setAction(@Nullable String str) {
        this.action = str;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    public final void setMessage(@Nullable String str) {
        this.message = str;
    }

    @Nullable
    public final Actors getData() {
        return this.data;
    }

    public final void setData(@Nullable Actors actors) {
        this.data = actors;
    }

    public final boolean isSuccess() {
        Object obj = this.success;
        if (obj instanceof Boolean) {
            if (obj != null) {
                return ((Boolean) obj).booleanValue();
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        } else if (!(obj instanceof Double)) {
            return false;
        } else {
            if (obj != null) {
                return ((int) ((Double) obj).doubleValue()) == 0;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Double");
        }
    }

    @NotNull
    public String toString() {
        return "RepData(success=" + this.success + ", action=" + this.action + ", message=" + this.message + ", data=" + this.data + ')';
    }
}
