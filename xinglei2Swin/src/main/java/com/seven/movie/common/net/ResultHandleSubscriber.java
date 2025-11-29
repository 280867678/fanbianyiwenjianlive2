package com.seven.movie.common.net;

import android.content.Context;
import com.common.use.util.StringUtils;
import com.common.use.util.ThrowableUtils;
import com.seven.movie.common.utils.ShowToast;
import com.seven.movie.commonres.utils.FileUtil;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.cache.session.SessionManager;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import me.jessyan.rxerrorhandler.handler.listener.ResponseErrorListener;
import org.jetbrains.annotations.NotNull;
import timber.log.Timber;
import timber.log.Timber.Tree;

public abstract class ResultHandleSubscriber<E> implements Observer<BaseRep<E>> {
    public static final String ERROR_CODE_BAD_NET = "1000";
    public static final String ERROR_CODE_DATA_PARSE = "1001";
    protected BaseRep<E> mBaseResponse;
    private Context mContext;
    private ResponseErrorListener mErrorHandler = new ResponseErrorListenerImpl();

    public void onComplete() {
    }

    public void onDataHandler(E e) {
    }

    public void onErrorHandlerCodeMsg(String str, String str2) {
    }

    protected void onNextPage(boolean z) {
    }

    protected void onPageHandler(int i) {
    }

    public void onSubscribe(Disposable disposable) {
    }

    public abstract void onSuccessHandler(E e) throws Exception;

    public void onSuccessMsg(String str) {
    }

    public ResultHandleSubscriber(Context context) {
        this.mContext = context;
    }

    public void onNext(BaseRep<E> baseRep) {
        try {
            this.mBaseResponse = baseRep;
            Tree tag = Timber.tag("TTT");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("handler data :");
            stringBuilder.append(baseRep);
            tag.i(stringBuilder.toString(), new Object[0]);
            Object imgAddr = baseRep.getImgAddr();
            if (StringUtils.isNotEmpty(imgAddr)) {
                SessionManager.getDefault().setImgHost(imgAddr);
            }
            imgAddr = baseRep.getVideoAddr();
            if (StringUtils.isNotEmpty(imgAddr)) {
                SessionManager.getDefault().setVideoHost(imgAddr);
            }
            imgAddr = baseRep.getData();
            if (baseRep.isSuccess()) {
                imgAddr = checkDataIsNull(imgAddr);
                onNextPage(baseRep.hasNextPage());
                onSuccessHandler(imgAddr);
                onPageHandler(baseRep.getCurrentPage());
                onSuccessMsg(baseRep.getDescription());
                return;
            }
            onErrorHandlerCode(baseRep.getCode());
            if (imgAddr != null) {
                onDataHandler(imgAddr);
            }
        } catch (BaseRep<E> baseRep2) {
            baseRep2.printStackTrace();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(ThrowableUtils.getFullStackTrace(baseRep2));
            stringBuilder2.append("\n\n");
            FileUtil.textToRequestFile(stringBuilder2.toString());
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(baseRep2.getMessage());
            stringBuilder2.append(" 错误码：");
            stringBuilder2.append(ERROR_CODE_DATA_PARSE);
            onErrorHandlerCode(stringBuilder2.toString());
        }
    }

    public Class<E> getGenericClass() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            return (Class) ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
        }
        return new Object().getClass();
    }

    public E checkDataIsNull(E e) {
        if (e != null) {
            return e;
        }
        Class genericClass = getGenericClass();
        if (genericClass == String.class) {
            return "";
        }
        if (genericClass == Integer.class) {
            return new Integer(0);
        }
        if (genericClass == Double.class) {
            return new Double(0.0d);
        }
        if (genericClass == Float.class) {
            return new Float(0.0f);
        }
        if (genericClass == Long.class) {
            return new Long(0);
        }
        if (genericClass == Boolean.class) {
            return new Boolean(false);
        }
        if (genericClass != List.class) {
            if (genericClass != ArrayList.class) {
                if (genericClass == Object.class) {
                    return new Object();
                }
                return e;
            }
        }
        return new ArrayList();
    }

    public void onError(Throwable th) {
        th.printStackTrace();
        th = th.getMessage();
        Timber.tag("onError").w(th, new Object[0]);
        if (!(th.contains("1301") || th.contains("1302") || th.contains("1303"))) {
            if (th.contains("1304") == null) {
                onErrorHandlerCode(ERROR_CODE_BAD_NET);
                onComplete();
            }
        }
        onErrorHandlerCode("");
        onComplete();
    }

    public void onErrorHandlerCode(String str) {
        if (str.equals(ERROR_CODE_BAD_NET)) {
            onErrorHandlerMsg("网络连接错误");
        } else if (str.equals(ERROR_CODE_DATA_PARSE)) {
            onErrorHandlerMsg("数据解析错误");
        } else if (!str.equals(ResultCode.CHANNEL_TOKEN_NO_EXIST)) {
            if (this.mBaseResponse == null) {
                onErrorHandlerMsg(str);
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.mBaseResponse.getDescription());
                stringBuilder.append("错误码：");
                stringBuilder.append(str);
                onErrorHandlerMsg(stringBuilder.toString());
            }
        }
        BaseRep baseRep = this.mBaseResponse;
        if (baseRep != null && StringUtils.isNotEmpty(baseRep.getDescription())) {
            onErrorHandlerCodeMsg(str, this.mBaseResponse.getDescription());
        }
    }

    public void onErrorHandlerMsg(@NotNull String str) {
        if (!(StringUtils.isEmpty(str) || str.contains(ResultCode.NO_SHOW_MESSAGE) || str.contains(ResultCode.TOURIST_REFRESH_TOKEN))) {
            if (!str.contains(ResultCode.TOURIST_LOGIN_TOKEN_SIGNIN)) {
                if (!str.contains(ResultCode.TOKEN_ERROR) && !str.contains(ResultCode.VOD_VIDEO_NO_WATCH) && !str.contains(ResultCode.CHANNEL_TOKEN_VALID) && !str.contains(ResultCode.SEARCH_GUID_EMPTY)) {
                    ShowToast.showShort(str);
                }
            }
        }
    }
}
