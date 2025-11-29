package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.XPopupUtils;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.ChatUitls;
import com.seven.movie.commonres.utils.TimeManager;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.dialog.C4417R;
import com.slzhibo.library.utils.LogConstants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\b\u0010\f\u001a\u00020\u0005H\u0014J\b\u0010\r\u001a\u00020\u0005H\u0014J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\u0006\u0010\u0010\u001a\u00020\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0011"}, m104d2 = {"Lcom/seven/movie/dialog/view/DedicatedServiceView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", LogConstants.SERVICE_TYPE, "", "(Landroid/content/Context;I)V", "(Landroid/content/Context;)V", "getServiceType", "()I", "setServiceType", "(I)V", "getImplLayoutId", "getMaxWidth", "init", "", "initView", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DedicatedServiceView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final int getServiceType() {
        return this.serviceType;
    }

    public final void setServiceType(int i) {
        this.serviceType = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DedicatedServiceView(@NotNull Context context, int i) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.serviceType = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_dedicated_service_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        initView();
    }

    public final void initView() {
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        String[] startAnaEndBigCustomerTime = sessionUser != null ? sessionUser.getStartAnaEndBigCustomerTime() : null;
        TextView tv_service_time = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_service_time);
        Intrinsics.checkNotNullExpressionValue(tv_service_time, "tv_service_time");
        TimeManager timeManager = TimeManager.INSTANCE;
        Intrinsics.checkNotNull(startAnaEndBigCustomerTime);
        tv_service_time.setText(timeManager.getServiceTime(startAnaEndBigCustomerTime));
        ((LinearLayout) _$_findCachedViewById(C4417R.C4422id.ll_service)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.DedicatedServiceView$initView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatUitls.setDedicatedServiceChat(DedicatedServiceView.this.getServiceType(), new View.OnClickListener() { // from class: com.seven.movie.dialog.view.DedicatedServiceView$initView$1.1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        DedicatedServiceView.this.dismiss();
                    }
                });
            }
        });
        ((LinearLayout) _$_findCachedViewById(C4417R.C4422id.ll_pt_service)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.DedicatedServiceView$initView$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
                Intrinsics.checkNotNullExpressionValue(channelInfo, "ChannelInfoMgr.getChannelInfo()");
                ChatUitls.setServiceShowPt(channelInfo.getRandomPrivilegePT(), DedicatedServiceView.this.getServiceType(), new View.OnClickListener() { // from class: com.seven.movie.dialog.view.DedicatedServiceView$initView$2.1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        DedicatedServiceView.this.dismiss();
                    }
                });
            }
        });
        ((ImageView) _$_findCachedViewById(C4417R.C4422id.ivClose)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.DedicatedServiceView$initView$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DedicatedServiceView.this.dismiss();
            }
        });
        ((LinearLayout) _$_findCachedViewById(C4417R.C4422id.ll_service_24)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.DedicatedServiceView$initView$4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatUitls.setServiceChat(DedicatedServiceView.this.getServiceType(), true);
                DedicatedServiceView.this.dismiss();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        int i = this.popupInfo.maxWidth;
        return i == 0 ? XPopupUtils.getWindowWidth(getContext()) : i;
    }
}
