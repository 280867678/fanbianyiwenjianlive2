package com.hex.wanshiwu.http;

import android.text.TextUtils;
import android.util.Log;
import com.aiyouni.sdd67.R;
import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.hex.wanshiwu.util.CommonUtil;
import com.hex.wanshiwu.util.ToastUtils;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.io.IOException;
import java.util.UnknownFormatConversionException;
import org.json.JSONException;
import retrofit2.HttpException;

/* loaded from: classes2.dex */
public abstract class RetrofitResultObserver<T> implements Observer<Result<T>> {
    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo119a(Disposable disposable) {
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo118a(Object obj) {
        m14844a((Result) ((Result) obj));
    }

    /* renamed from: b */
    public void mo9087b(T t) {
    }

    /* renamed from: b */
    public final void m14843b(Throwable th) {
        RetrofitResultException retrofitResultException = new RetrofitResultException(1000, "UNKNOWN ERROR", th);
        ToastUtils.m14679a("未知错误");
        mo9088a(retrofitResultException);
    }

    @Override // io.reactivex.Observer
    /* renamed from: c */
    public void mo115c() {
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo117a(Throwable th) {
        th.printStackTrace();
        if (th instanceof HttpException) {
            HttpException httpException = (HttpException) th;
            mo9088a(new RetrofitResultException(httpException.m250b(), "non-200 HTTP ERROR", httpException));
        } else if (th instanceof IOException) {
            RetrofitResultException retrofitResultException = new RetrofitResultException(0, "NETWORK ERROR", th);
            ToastUtils.m14680a((int) R.string.no_network);
            mo9088a(retrofitResultException);
        } else if ((th instanceof UnknownFormatConversionException) || (th instanceof JsonIOException) || (th instanceof JSONException) || (th instanceof JsonParseException) || (th instanceof JsonSyntaxException)) {
            mo9088a(new RetrofitResultException(1001, "PARSE ERROR", th));
        } else {
            m14843b(th);
        }
    }

    /* loaded from: classes2.dex */
    public static class RetrofitResultException extends RuntimeException {

        /* renamed from: a */
        public int f28659a;

        /* renamed from: b */
        public String f28660b;

        public RetrofitResultException(int i, String str) {
            this.f28659a = i;
            this.f28660b = str;
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "http code = " + this.f28659a + "\n cause = " + this.f28660b + "\n" + super.toString();
        }

        public RetrofitResultException(int i, String str, Throwable th) {
            this.f28659a = i;
            this.f28660b = str;
        }
    }

    /* renamed from: a */
    public void m14844a(Result<T> result) {
        if (result != null) {
            if (TextUtils.equals("0", result.f28653a)) {
                try {
                    mo9087b((RetrofitResultObserver<T>) result.f28655c);
                } catch (Exception e) {
                    e.printStackTrace();
                    mo117a((Throwable) new RetrofitResultException(CommonUtil.m14711b(result.f28653a), result.f28654b));
                }
            } else {
                mo9090a(CommonUtil.m14711b(result.f28653a), result);
            }
        }
    }

    /* renamed from: a */
    public void mo9090a(int i, Result<T> result) {
        if (!TextUtils.isEmpty(result.f28654b) && !result.f28654b.equals("success")) {
            ToastUtils.m14679a(result.f28654b);
        }
    }

    /* renamed from: a */
    public void mo9088a(RetrofitResultException retrofitResultException) {
        retrofitResultException.printStackTrace();
        Log.e("com.hex.wanshiwu", "onError: " + retrofitResultException.toString());
    }
}
