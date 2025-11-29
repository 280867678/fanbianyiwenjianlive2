package com.seven.movie.community.mvp.ui.adapter.content;

import android.app.Activity;
import android.content.Intent;
import android.os.Build.VERSION;
import android.view.View;
import android.widget.ImageView;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.content.ContextCompat;
import androidx.core.util.Pair;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.community.bean.rep.CommunityTypeItem;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.community.R;
import com.seven.movie.community.mvp.ui.activity.CommunityPreviewActivity;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ$\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0019\u001a\u00020\u0005H\u0016J*\u0010\u001a\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001bj\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c`\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u0005H\u0016J\u000e\u0010!\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\nJ\b\u0010\"\u001a\u00020\u0016H\u0002J \u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0005H\u0002J4\u0010)\u001a\u00020\u00162\u0006\u0010$\u001a\u00020%2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0+2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u001cH\u0002J\b\u0010/\u001a\u00020\u0005H\u0016R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u00060"}, d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/content/ContentAdapterProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "type", "", "manager", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "(ILandroidx/recyclerview/widget/RecyclerView$LayoutManager;)V", "imageClick", "", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "Lkotlin/Lazy;", "getManager", "()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "getType", "()I", "convert", "", "holder", "p1", "position", "convertList", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/community/bean/rep/CommunityTypeItem;", "Lkotlin/collections/ArrayList;", "searchResult", "", "layout", "setImageClick", "showConfuseReason", "showPictureViewer", "activity", "Landroid/app/Activity;", "currentIV", "Landroid/widget/ImageView;", "currentSelectPosition", "startActivity", "pair", "Landroidx/core/util/Pair;", "Landroid/view/View;", "", "model", "viewType", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ContentAdapterProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    private boolean imageClick = true;
    private final Lazy mPopupWindowService$delegate = LazyKt.lazy(ContentAdapterProvider$mPopupWindowService$2.INSTANCE);
    @NotNull
    private final LayoutManager manager;
    private final int type;

    private final PopupWindowService getMPopupWindowService() {
        return (PopupWindowService) this.mPopupWindowService$delegate.getValue();
    }

    public ContentAdapterProvider(int i, @NotNull LayoutManager layoutManager) {
        Intrinsics.checkNotNullParameter(layoutManager, ConstantUtils.BUNDLE_VALUE_MANAGER);
        this.type = i;
        this.manager = layoutManager;
    }

    @NotNull
    public final LayoutManager getManager() {
        return this.manager;
    }

    public final int getType() {
        return this.type;
    }

    public int layout() {
        return R.layout.item_content_normal;
    }

    public int viewType() {
        return this.type;
    }

    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable MultiTypeItem multiTypeItem, int i) {
        MultiTypeItem multiTypeItem2 = multiTypeItem != null ? (CommunityTypeItem) multiTypeItem.getData() : null;
        if (multiTypeItem2 != null && hLWBaseViewHolder != null) {
            ImageView imageView = (ImageView) hLWBaseViewHolder.getView(R.id.iv_community_image);
            if (imageView != null) {
                new HImageConfig(imageView.getContext()).loadImg(imageView, multiTypeItem2.getUrl(), false, true);
                Pair pair = new Pair(imageView, String.valueOf(multiTypeItem2.getImageShareKey()));
                AppManager appManager = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                Activity topActivity = appManager.getTopActivity();
                Intrinsics.checkNotNull(topActivity);
                Intrinsics.checkNotNullExpressionValue(topActivity, "AppManager.getAppManager().topActivity!!");
                imageView.setOnClickListener(new ContentAdapterProvider$convert$$inlined$let$lambda$1(topActivity, imageView, multiTypeItem2, this, hLWBaseViewHolder, i));
            }
        }
    }

    private final void showPictureViewer(Activity activity, ImageView imageView, int i) {
        List list = this.mData;
        Intrinsics.checkNotNullExpressionValue(list, "mData");
        ArrayList convertList = convertList(list);
        Iterable arrayList = new ArrayList();
        Iterator it = convertList.iterator();
        while (it.hasNext()) {
            CommunityTypeItem communityTypeItem = (CommunityTypeItem) it.next();
            String url = communityTypeItem != null ? communityTypeItem.getUrl() : null;
            if (url != null) {
                url = SessionManager.getDefault().getImgHost(url);
                if (url != null) {
                    arrayList.add(url);
                }
            }
        }
        PopupWindowService mPopupWindowService = getMPopupWindowService();
        if (mPopupWindowService != null) {
            mPopupWindowService.largeImageViewerPopupView(activity, imageView, i, CollectionsKt.toList(arrayList), true, new ContentAdapterProvider$showPictureViewer$2(this));
        }
    }

    private final void startActivity(Activity activity, Pair<View, String> pair, int i, CommunityTypeItem communityTypeItem) {
        Intent intent = new Intent(activity, CommunityPreviewActivity.class);
        intent.putExtra(CommunityPreviewActivity.SELECT, i);
        i = this.mData;
        Intrinsics.checkNotNullExpressionValue(i, "mData");
        intent.putExtra(CommunityPreviewActivity.DATA, convertList(i));
        if (VERSION.SDK_INT >= 21) {
            pair = ActivityOptionsCompat.makeSceneTransitionAnimation(activity, (View) pair.first, (String) pair.second);
            Intrinsics.checkNotNullExpressionValue(pair, "ActivityOptionsCompat\n  … pair.first, pair.second)");
            RankDataHelper.INSTANCE.setImageShareKey(communityTypeItem.getImageShareKey());
            RankDataHelper.INSTANCE.setLayoutManager(this.manager);
            ContextCompat.startActivity(activity, intent, pair.toBundle());
            return;
        }
        activity.startActivity(intent);
    }

    private final void showConfuseReason() {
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
        Object arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (MultiTypeItem data : list) {
            arrayList.add((CommunityTypeItem) data.getData());
        }
        return arrayList;
    }
}
