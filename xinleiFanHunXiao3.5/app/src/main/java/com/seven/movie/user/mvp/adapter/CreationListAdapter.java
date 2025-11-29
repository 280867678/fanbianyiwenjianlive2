package com.seven.movie.user.mvp.adapter;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.common.use.util.EncodeUtils;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.HLWurlUtils;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.model.entity.rep.MakeMoneyp;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002J\u0012\u0010\r\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¨\u0006\u000e"}, m104d2 = {"Lcom/seven/movie/user/mvp/adapter/CreationListAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/user/mvp/model/entity/rep/MakeMoneyp;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "item", "getH5Url", "", "url1", "title", "getUrl", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class CreationListAdapter extends HLWBaseAdapter<MakeMoneyp, HLWBaseViewHolder> {
    public CreationListAdapter() {
        super(C5753R.C5760layout.item_creation);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable final MakeMoneyp makeMoneyp) {
        ImageView imageView;
        View view;
        String str = null;
        HImageConfig hImageConfig = hLWBaseViewHolder != null ? hLWBaseViewHolder.getmHImageConfig() : null;
        if (hLWBaseViewHolder != null) {
            imageView = (ImageView) hLWBaseViewHolder.getView(C5753R.C5758id.iv_card);
        } else {
            imageView = null;
        }
        if (hImageConfig != null) {
            Intrinsics.checkNotNull(imageView);
            if (makeMoneyp != null) {
                str = makeMoneyp.getImgUrl();
            }
            hImageConfig.loadGifImg(imageView, StringUtils.emptyString(str));
        }
        if (hLWBaseViewHolder != null && (view = hLWBaseViewHolder.itemView) != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.adapter.CreationListAdapter$convert$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    String url;
                    String h5Url;
                    MakeMoneyp makeMoneyp2 = makeMoneyp;
                    String str2 = null;
                    if (makeMoneyp2 == null || makeMoneyp2.getTargetType() != 1) {
                        Bundle bundle = new Bundle();
                        CreationListAdapter creationListAdapter = CreationListAdapter.this;
                        MakeMoneyp makeMoneyp3 = makeMoneyp;
                        url = creationListAdapter.getUrl(makeMoneyp3 != null ? makeMoneyp3.getTargetValue() : null);
                        bundle.putString(ApiConstant.WEB_URL, url);
                        bundle.putBoolean(ApiConstant.IS_VIDEO_MAKE_MONEY, true);
                        MakeMoneyp makeMoneyp4 = makeMoneyp;
                        if (makeMoneyp4 != null) {
                            str2 = makeMoneyp4.getTitle();
                        }
                        bundle.putString("title", str2);
                        bundle.putBoolean(ApiConstant.SHOW_TITLE, false);
                        bundle.putBoolean(ApiConstant.WEB_HAS_RIGHT_ICON, true);
                        StartActivityUtils.normalWebviewActivity(bundle);
                        return;
                    }
                    AppManager appManager = AppManager.getAppManager();
                    Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                    Activity topActivity = appManager.getTopActivity();
                    CreationListAdapter creationListAdapter2 = CreationListAdapter.this;
                    MakeMoneyp makeMoneyp5 = makeMoneyp;
                    String targetValue = makeMoneyp5 != null ? makeMoneyp5.getTargetValue() : null;
                    Intrinsics.checkNotNullExpressionValue(targetValue, "item?.targetValue");
                    MakeMoneyp makeMoneyp6 = makeMoneyp;
                    if (makeMoneyp6 != null) {
                        str2 = makeMoneyp6.getTitle();
                    }
                    Intrinsics.checkNotNullExpressionValue(str2, "item?.title");
                    h5Url = creationListAdapter2.getH5Url(targetValue, str2);
                    WebViewUtils.startWebViewActivity(topActivity, h5Url, "链接地址错误");
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getUrl(String str) {
        boolean startsWith$default;
        String str2;
        boolean contains$default;
        String emptyString = StringUtils.emptyString(str);
        Intrinsics.checkNotNullExpressionValue(emptyString, "StringUtils.emptyString(url1)");
        startsWith$default = StringsKt__StringsJVMKt.startsWith$default(emptyString, "http", false, 2, null);
        if (!startsWith$default) {
            SessionManager sessionManager = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
            SessionBrand sessionBrand = sessionManager.getSessionBrand();
            str2 = Intrinsics.stringPlus(sessionBrand != null ? sessionBrand.getH5DownUrl() : null, str);
        } else {
            str2 = str;
        }
        String emptyString2 = StringUtils.emptyString(str);
        Intrinsics.checkNotNullExpressionValue(emptyString2, "StringUtils.emptyString(url1)");
        contains$default = StringsKt__StringsKt.contains$default((CharSequence) emptyString2, (CharSequence) "?", false, 2, (Object) null);
        if (contains$default) {
            return Intrinsics.stringPlus(str2, "n=1");
        }
        return str2 + "?n=1";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getH5Url(String str, String str2) {
        boolean startsWith$default;
        boolean contains$default;
        String emptyString = StringUtils.emptyString(str);
        Intrinsics.checkNotNullExpressionValue(emptyString, "StringUtils.emptyString(url1)");
        startsWith$default = StringsKt__StringsJVMKt.startsWith$default(emptyString, "http", false, 2, null);
        if (!startsWith$default) {
            SessionManager sessionManager = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
            SessionBrand sessionBrand = sessionManager.getSessionBrand();
            str = Intrinsics.stringPlus(sessionBrand != null ? sessionBrand.getH5DownUrl() : null, str);
        }
        String urlEncode = EncodeUtils.urlEncode(HLWurlUtils.getWebSiteUrl());
        SessionManager sessionManager2 = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager2, "MMKVSessionManager.getDefault()");
        String invitationCode = sessionManager2.getInvitationCode();
        String urlEncode2 = EncodeUtils.urlEncode(str2);
        String emptyString2 = StringUtils.emptyString(str);
        Intrinsics.checkNotNullExpressionValue(emptyString2, "StringUtils.emptyString(url)");
        contains$default = StringsKt__StringsKt.contains$default((CharSequence) emptyString2, (CharSequence) "?", false, 2, (Object) null);
        if (contains$default) {
            return str + "tit=" + urlEncode2 + "&h=" + urlEncode + "&c=" + invitationCode;
        }
        return str + "?tit=" + urlEncode2 + "&h=" + urlEncode + "&c=" + invitationCode;
    }
}
