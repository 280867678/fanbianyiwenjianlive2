package com.seven.movie.community.mvp.p073ui.adapter.content;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.content.ContextCompat;
import androidx.core.util.Pair;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.common.use.delayclick.HOnClickListener;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.community.bean.rep.CommunityTypeItem;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.p071im.service.ImageSelectCallBack;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.p073ui.activity.CommunityPreviewActivity;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ$\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0019\u001a\u00020\u0005H\u0016J*\u0010\u001a\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001bj\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c`\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u0005H\u0016J\u000e\u0010!\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\nJ\b\u0010\"\u001a\u00020\u0016H\u0002J \u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0005H\u0002J4\u0010)\u001a\u00020\u00162\u0006\u0010$\u001a\u00020%2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0+2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u001cH\u0002J\b\u0010/\u001a\u00020\u0005H\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u00060"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/content/ContentAdapterProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "type", "", ConstantUtils.BUNDLE_VALUE_MANAGER, "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "(ILandroidx/recyclerview/widget/RecyclerView$LayoutManager;)V", "imageClick", "", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "Lkotlin/Lazy;", "getManager", "()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "getType", "()I", "convert", "", "holder", "p1", "position", "convertList", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/community/bean/rep/CommunityTypeItem;", "Lkotlin/collections/ArrayList;", ConstantUtils.SEARCH_RESULT, "", TtmlNode.TAG_LAYOUT, "setImageClick", "showConfuseReason", "showPictureViewer", "activity", "Landroid/app/Activity;", "currentIV", "Landroid/widget/ImageView;", "currentSelectPosition", "startActivity", "pair", "Landroidx/core/util/Pair;", "Landroid/view/View;", "", "model", "viewType", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.adapter.content.ContentAdapterProvider */
/* loaded from: classes11.dex */
public final class ContentAdapterProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    private boolean imageClick = true;
    private final Lazy mPopupWindowService$delegate;
    @NotNull
    private final RecyclerView.LayoutManager manager;
    private final int type;

    private final PopupWindowService getMPopupWindowService() {
        return (PopupWindowService) this.mPopupWindowService$delegate.getValue();
    }

    public ContentAdapterProvider(int i, @NotNull RecyclerView.LayoutManager manager) {
        Lazy lazy;
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.type = i;
        this.manager = manager;
        lazy = LazyKt__LazyJVMKt.lazy(ContentAdapterProvider$mPopupWindowService$2.INSTANCE);
        this.mPopupWindowService$delegate = lazy;
    }

    @NotNull
    public final RecyclerView.LayoutManager getManager() {
        return this.manager;
    }

    public final int getType() {
        return this.type;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C4334R.C4341layout.item_content_normal;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return this.type;
    }

    public void convert(@Nullable final HLWBaseViewHolder hLWBaseViewHolder, @Nullable MultiTypeItem multiTypeItem, final int i) {
        final ImageView imageView;
        final CommunityTypeItem communityTypeItem = multiTypeItem != null ? (CommunityTypeItem) multiTypeItem.getData() : null;
        if (communityTypeItem != null && hLWBaseViewHolder != null && (imageView = (ImageView) hLWBaseViewHolder.getView(C4334R.C4339id.iv_community_image)) != null) {
            new HImageConfig(imageView.getContext()).loadImg(imageView, communityTypeItem.getUrl(), false, true);
            new Pair(imageView, String.valueOf(communityTypeItem.getImageShareKey()));
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            final Activity topActivity = appManager.getTopActivity();
            Intrinsics.checkNotNull(topActivity);
            Intrinsics.checkNotNullExpressionValue(topActivity, "AppManager.getAppManager().topActivity!!");
            imageView.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.adapter.content.ContentAdapterProvider$convert$$inlined$let$lambda$1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(@Nullable View view) {
                    boolean z;
                    SessionManager sessionManager = SessionManager.getDefault();
                    Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
                    SessionUser sessionUser = sessionManager.getSessionUser();
                    boolean auth = sessionUser != null ? sessionUser.getAuth("10") : false;
                    z = this.imageClick;
                    if (!z) {
                        return;
                    }
                    if (auth) {
                        this.showPictureViewer(topActivity, imageView, i);
                    } else {
                        this.showConfuseReason();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPictureViewer(Activity activity, ImageView imageView, int i) {
        List<Object> list;
        String imgHost;
        List<T> mData = this.mData;
        Intrinsics.checkNotNullExpressionValue(mData, "mData");
        ArrayList<CommunityTypeItem> convertList = convertList(mData);
        ArrayList arrayList = new ArrayList();
        Iterator<CommunityTypeItem> it2 = convertList.iterator();
        while (it2.hasNext()) {
            CommunityTypeItem next = it2.next();
            String url = next != null ? next.getUrl() : null;
            if (!(url == null || (imgHost = SessionManager.getDefault().getImgHost(url)) == null)) {
                arrayList.add(imgHost);
            }
        }
        PopupWindowService mPopupWindowService = getMPopupWindowService();
        if (mPopupWindowService != null) {
            list = CollectionsKt___CollectionsKt.toList(arrayList);
            mPopupWindowService.largeImageViewerPopupView(activity, imageView, i, list, true, new ImageSelectCallBack() { // from class: com.seven.movie.community.mvp.ui.adapter.content.ContentAdapterProvider$showPictureViewer$2
                @Override // com.seven.movie.commonservice.p071im.service.ImageSelectCallBack
                @NotNull
                public ImageView getCurrentImageView(int i2) {
                    View findViewByPosition = ContentAdapterProvider.this.getManager().findViewByPosition(i2);
                    ImageView imageView2 = findViewByPosition != null ? (ImageView) findViewByPosition.findViewById(C4334R.C4339id.iv_community_image) : null;
                    if (imageView2 != null) {
                        return imageView2;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.ImageView");
                }
            });
        }
    }

    private final void startActivity(Activity activity, Pair<View, String> pair, int i, CommunityTypeItem communityTypeItem) {
        Intent intent = new Intent(activity, CommunityPreviewActivity.class);
        intent.putExtra(CommunityPreviewActivity.SELECT, i);
        List<T> mData = this.mData;
        Intrinsics.checkNotNullExpressionValue(mData, "mData");
        intent.putExtra(CommunityPreviewActivity.DATA, convertList(mData));
        if (Build.VERSION.SDK_INT >= 21) {
            ActivityOptionsCompat makeSceneTransitionAnimation = ActivityOptionsCompat.makeSceneTransitionAnimation(activity, pair.first, pair.second);
            Intrinsics.checkNotNullExpressionValue(makeSceneTransitionAnimation, "ActivityOptionsCompat\n  … pair.first, pair.second)");
            RankDataHelper.INSTANCE.setImageShareKey(communityTypeItem.getImageShareKey());
            RankDataHelper.INSTANCE.setLayoutManager(this.manager);
            ContextCompat.startActivity(activity, intent, makeSceneTransitionAnimation.toBundle());
            return;
        }
        activity.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showConfuseReason() {
        PopupWindowService mPopupWindowService = getMPopupWindowService();
        if (mPopupWindowService != null) {
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            mPopupWindowService.centerPopupChoose(appManager.getTopActivity(), "成为【超级VIP】即可查看大图", "去购买", ContentAdapterProvider$showConfuseReason$1.INSTANCE, "取消", null);
        }
    }

    public final void setImageClick(boolean z) {
        this.imageClick = z;
    }

    private final ArrayList<CommunityTypeItem> convertList(List<MultiTypeItem> list) {
        int collectionSizeOrDefault;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
        ArrayList<CommunityTypeItem> arrayList = new ArrayList<>(collectionSizeOrDefault);
        for (MultiTypeItem multiTypeItem : list) {
            arrayList.add((CommunityTypeItem) multiTypeItem.getData());
        }
        return arrayList;
    }
}
