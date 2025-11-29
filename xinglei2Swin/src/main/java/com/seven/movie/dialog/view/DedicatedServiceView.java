package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.XPopupUtils;
import com.seven.movie.commonres.utils.TimeManager;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.dialog.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\b\u0010\f\u001a\u00020\u0005H\u0014J\b\u0010\r\u001a\u00020\u0005H\u0014J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\u0006\u0010\u0010\u001a\u00020\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/seven/movie/dialog/view/DedicatedServiceView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "serviceType", "", "(Landroid/content/Context;I)V", "(Landroid/content/Context;)V", "getServiceType", "()I", "setServiceType", "(I)V", "getImplLayoutId", "getMaxWidth", "init", "", "initView", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class DedicatedServiceView extends CenterPopupView {
    private HashMap _$_findViewCache;
    private int serviceType;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public DedicatedServiceView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
    }

    public final int getServiceType() {
        return this.serviceType;
    }

    public final void setServiceType(int i) {
        this.serviceType = i;
    }

    public DedicatedServiceView(@NotNull Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        this(context);
        this.serviceType = i;
    }

    protected int getImplLayoutId() {
        return R.layout.m_dedicated_service_view;
    }

    protected void init() {
        super.init();
        initView();
    }

    public final void initView() {
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = iSessionUser.getSessionUser();
        Object startAnaEndBigCustomerTime = sessionUser != null ? sessionUser.getStartAnaEndBigCustomerTime() : null;
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_service_time);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_service_time");
        TimeManager timeManager = TimeManager.INSTANCE;
        Intrinsics.checkNotNull(startAnaEndBigCustomerTime);
        textView.setText(timeManager.getServiceTime(startAnaEndBigCustomerTime));
        ((LinearLayout) _$_findCachedViewById(R.id.ll_service)).setOnClickListener(new DedicatedServiceView$initView$1(this));
        ((LinearLayout) _$_findCachedViewById(R.id.ll_pt_service)).setOnClickListener(new DedicatedServiceView$initView$2(this));
        ((ImageView) _$_findCachedViewById(R.id.ivClose)).setOnClickListener(new DedicatedServiceView$initView$3(this));
        ((LinearLayout) _$_findCachedViewById(R.id.ll_service_24)).setOnClickListener(new DedicatedServiceView$initView$4(this));
    }

    protected int getMaxWidth() {
        int i = this.popupInfo.maxWidth;
        return i == 0 ? XPopupUtils.getWindowWidth(getContext()) : i;
    }
}
