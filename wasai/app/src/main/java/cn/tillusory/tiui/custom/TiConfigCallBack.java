package cn.tillusory.tiui.custom;

/* loaded from: classes.dex */
public interface TiConfigCallBack<T> {
    void fail(Exception exc);

    void success(T t);
}
