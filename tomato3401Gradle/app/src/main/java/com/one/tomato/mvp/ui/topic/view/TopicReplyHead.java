package com.one.tomato.mvp.ui.topic.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.broccoli.bh.R;
import com.one.tomato.R$id;
import com.one.tomato.adapter.ImageGridAdapter;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.VideoCommentList;
import com.one.tomato.entity.db.LevelBean;
import com.one.tomato.mvp.ui.mine.view.NewMyHomePageActivity;
import com.one.tomato.mvp.ui.post.utils.PostUtils;
import com.one.tomato.mvp.ui.showimage.ImageShowActivity;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.thirdpart.roundimage.RoundedImageView;
import com.one.tomato.thirdpart.video.controller.StartUpVideoController;
import com.one.tomato.thirdpart.video.player.StartUpVideoView;
import com.one.tomato.utils.DisplayMetricsUtils;
import com.one.tomato.utils.UserPermissionUtil;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.one.tomato.widget.NoScrollGridView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: TopicReplyHead.kt */
/* loaded from: classes3.dex */
public final class TopicReplyHead extends RelativeLayout {
    private HashMap _$_findViewCache;
    private VideoCommentList videoCommentList;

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

    public TopicReplyHead(Context context) {
        super(context);
        LayoutInflater.from(context).inflate(R.layout.topic_reply_item_head, this);
        initView();
    }

    private final void initView() {
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.main_relate_video);
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.topic.view.TopicReplyHead$initView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TopicReplyHead.this.showAdVideo();
                }
            });
        }
        RoundedImageView roundedImageView = (RoundedImageView) _$_findCachedViewById(R$id.main_head);
        if (roundedImageView != null) {
            roundedImageView.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.topic.view.TopicReplyHead$initView$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoCommentList videoCommentList;
                    NewMyHomePageActivity.Companion companion = NewMyHomePageActivity.Companion;
                    Context context = TopicReplyHead.this.getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                    videoCommentList = TopicReplyHead.this.videoCommentList;
                    companion.startActivity(context, videoCommentList != null ? videoCommentList.getMemberId() : 0);
                }
            });
        }
        TextView textView = (TextView) _$_findCachedViewById(R$id.main_text_name);
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.topic.view.TopicReplyHead$initView$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoCommentList videoCommentList;
                    NewMyHomePageActivity.Companion companion = NewMyHomePageActivity.Companion;
                    Context context = TopicReplyHead.this.getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                    videoCommentList = TopicReplyHead.this.videoCommentList;
                    companion.startActivity(context, videoCommentList != null ? videoCommentList.getMemberId() : 0);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0182  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setVideoComment(final VideoCommentList videoCommentList) {
        int i;
        String[] strArr;
        List list;
        boolean z;
        List<String> split;
        List list2;
        boolean z2;
        if (videoCommentList != null) {
            this.videoCommentList = videoCommentList;
            ImageLoaderUtil.loadHeadImage(getContext(), (RoundedImageView) _$_findCachedViewById(R$id.main_head), new ImageBean(videoCommentList.getAvatar()));
            TextView textView = (TextView) _$_findCachedViewById(R$id.main_text_name);
            String str = "";
            if (textView != null) {
                String name = videoCommentList.getName();
                if (name == null) {
                    name = str;
                }
                textView.setText(name);
            }
            TextView textView2 = (TextView) _$_findCachedViewById(R$id.main_text_time);
            if (textView2 != null) {
                String commentTime = videoCommentList.getCommentTime();
                if (commentTime == null) {
                    commentTime = str;
                }
                textView2.setText(commentTime);
            }
            UserPermissionUtil.getInstance().userLevelNickShow((ImageView) _$_findCachedViewById(R$id.main_iv_comment_level_nick), new LevelBean(videoCommentList.getCurrentLevelIndex()));
            if (videoCommentList.getVipType() > 0) {
                ImageView imageView = (ImageView) _$_findCachedViewById(R$id.main_iv_comment_vip);
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
            } else {
                ImageView imageView2 = (ImageView) _$_findCachedViewById(R$id.main_iv_comment_vip);
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
            }
            if (videoCommentList.getIsThumbsUp() == 1) {
                ImageView imageView3 = (ImageView) _$_findCachedViewById(R$id.main_iv_thumb);
                if (imageView3 != null) {
                    imageView3.setSelected(true);
                }
                TextView textView3 = (TextView) _$_findCachedViewById(R$id.main_tv_thumb_num);
                if (textView3 != null) {
                    textView3.setText(String.valueOf(videoCommentList.getGoodNum()));
                }
            }
            TextView textView4 = (TextView) _$_findCachedViewById(R$id.main_text_des);
            if (textView4 != null) {
                String content = videoCommentList.getContent();
                if (content != null) {
                    str = content;
                }
                textView4.setText(str);
            }
            if (!TextUtils.isEmpty(videoCommentList.getSecVideoCover())) {
                RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.main_relate_video);
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                }
                setVideoWidthAndHeight(PostUtils.INSTANCE.isVideoLand(videoCommentList.getImageSize()));
                ImageLoaderUtil.loadRecyclerThumbImage(getContext(), (RoundedImageView) _$_findCachedViewById(R$id.main_video_cover), new ImageBean(videoCommentList.getSecVideoCover()));
            }
            if (!TextUtils.isEmpty(videoCommentList.getSecImageUrl())) {
                NoScrollGridView noScrollGridView = (NoScrollGridView) _$_findCachedViewById(R$id.main_gridView);
                if (noScrollGridView != null) {
                    noScrollGridView.setVisibility(0);
                }
                if (!TextUtils.isEmpty(videoCommentList.getSecImageUrl())) {
                    String secImageUrl = videoCommentList.getSecImageUrl();
                    if (!(secImageUrl == null || (split = new Regex(";").split(secImageUrl, 0)) == null)) {
                        if (!split.isEmpty()) {
                            ListIterator<String> listIterator = split.listIterator(split.size());
                            while (listIterator.hasPrevious()) {
                                if (listIterator.previous().length() == 0) {
                                    z2 = true;
                                    continue;
                                } else {
                                    z2 = false;
                                    continue;
                                }
                                if (!z2) {
                                    list2 = CollectionsKt___CollectionsKt.take(split, listIterator.nextIndex() + 1);
                                    break;
                                }
                            }
                        }
                        list2 = CollectionsKt__CollectionsKt.emptyList();
                        if (list2 != null) {
                            Object[] array = list2.toArray(new String[0]);
                            if (array != null) {
                                String[] strArr2 = (String[]) array;
                                if (strArr2 != null) {
                                    i = strArr2.length;
                                    if (i <= 0) {
                                        NoScrollGridView noScrollGridView2 = (NoScrollGridView) _$_findCachedViewById(R$id.main_gridView);
                                        if (noScrollGridView2 != null) {
                                            noScrollGridView2.setVisibility(0);
                                        }
                                        final ArrayList arrayList = new ArrayList();
                                        if (!TextUtils.isEmpty(videoCommentList.getSecImageUrl())) {
                                            String secImageUrl2 = videoCommentList.getSecImageUrl();
                                            Intrinsics.checkExpressionValueIsNotNull(secImageUrl2, "videoCommentList!!.secImageUrl");
                                            List<String> split2 = new Regex(";").split(secImageUrl2, 0);
                                            if (!split2.isEmpty()) {
                                                ListIterator<String> listIterator2 = split2.listIterator(split2.size());
                                                while (listIterator2.hasPrevious()) {
                                                    if (listIterator2.previous().length() == 0) {
                                                        z = true;
                                                        continue;
                                                    } else {
                                                        z = false;
                                                        continue;
                                                    }
                                                    if (!z) {
                                                        list = CollectionsKt___CollectionsKt.take(split2, listIterator2.nextIndex() + 1);
                                                        break;
                                                    }
                                                }
                                            }
                                            list = CollectionsKt__CollectionsKt.emptyList();
                                            Object[] array2 = list.toArray(new String[0]);
                                            if (array2 != null) {
                                                strArr = (String[]) array2;
                                            } else {
                                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                                            }
                                        } else {
                                            strArr = new String[0];
                                        }
                                        for (String str2 : strArr) {
                                            ImageBean imageBean = new ImageBean();
                                            imageBean.setImage(str2);
                                            imageBean.setSecret(true);
                                            arrayList.add(imageBean);
                                        }
                                        ImageGridAdapter imageGridAdapter = new ImageGridAdapter(getContext(), arrayList, R.layout.item_img_grid);
                                        NoScrollGridView noScrollGridView3 = (NoScrollGridView) _$_findCachedViewById(R$id.main_gridView);
                                        if (noScrollGridView3 != null) {
                                            noScrollGridView3.setAdapter((ListAdapter) imageGridAdapter);
                                        }
                                        NoScrollGridView noScrollGridView4 = (NoScrollGridView) _$_findCachedViewById(R$id.main_gridView);
                                        if (noScrollGridView4 != null) {
                                            noScrollGridView4.setOnItemClickListener(new AdapterView.OnItemClickListener(arrayList, this, videoCommentList) { // from class: com.one.tomato.mvp.ui.topic.view.TopicReplyHead$setVideoComment$$inlined$let$lambda$1
                                                final /* synthetic */ ArrayList $imageBeans;
                                                final /* synthetic */ TopicReplyHead this$0;

                                                @Override // android.widget.AdapterView.OnItemClickListener
                                                public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                                                    ImageShowActivity.Companion companion = ImageShowActivity.Companion;
                                                    Context context = this.this$0.getContext();
                                                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                                                    companion.startActivity(context, this.$imageBeans, i2);
                                                }
                                            });
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                            }
                        }
                    }
                    i = 0;
                    if (i <= 0) {
                    }
                }
            }
        }
    }

    private final void setVideoWidthAndHeight(boolean z) {
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.main_relate_video);
        ViewGroup.LayoutParams layoutParams = relativeLayout != null ? relativeLayout.getLayoutParams() : null;
        if (z) {
            if (layoutParams != null) {
                layoutParams.width = (int) DisplayMetricsUtils.dp2px(305.0f);
            }
            if (layoutParams != null) {
                layoutParams.height = (int) DisplayMetricsUtils.dp2px(170.0f);
                return;
            }
            return;
        }
        if (layoutParams != null) {
            layoutParams.width = (int) DisplayMetricsUtils.dp2px(170.0f);
        }
        if (layoutParams != null) {
            layoutParams.height = (int) DisplayMetricsUtils.dp2px(305.0f);
        }
    }

    public final void showNoData(boolean z) {
        if (z) {
            RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.relate_no_data);
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
                return;
            }
            return;
        }
        RelativeLayout relativeLayout2 = (RelativeLayout) _$_findCachedViewById(R$id.relate_no_data);
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
    }

    public final void showAdVideo() {
        boolean endsWith$default;
        StartUpVideoView videoView = (StartUpVideoView) _$_findCachedViewById(R$id.videoView);
        Intrinsics.checkExpressionValueIsNotNull(videoView, "videoView");
        videoView.setVisibility(0);
        RoundedImageView roundedImageView = (RoundedImageView) _$_findCachedViewById(R$id.main_video_cover);
        if (roundedImageView != null) {
            roundedImageView.setVisibility(8);
        }
        ImageView imageView = (ImageView) _$_findCachedViewById(R$id.image_video_play);
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        DomainServer domainServer = DomainServer.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(domainServer, "DomainServer.getInstance()");
        String ttViewVideoView2 = domainServer.getTtViewVideoView2();
        VideoCommentList videoCommentList = this.videoCommentList;
        String secVideoUrl = videoCommentList != null ? videoCommentList.getSecVideoUrl() : null;
        if (!TextUtils.isEmpty(secVideoUrl) && secVideoUrl != null) {
            endsWith$default = StringsKt__StringsJVMKt.endsWith$default(secVideoUrl, "/index.m3u8", false, 2, null);
            if (!endsWith$default) {
                secVideoUrl = secVideoUrl + "/index.m3u8";
            }
        }
        String str = ttViewVideoView2 + secVideoUrl;
        Context context = getContext();
        if (context != null) {
            StartUpVideoController startUpVideoController = new StartUpVideoController(context);
            VideoCommentList videoCommentList2 = this.videoCommentList;
            ImageBean imageBean = new ImageBean(videoCommentList2 != null ? videoCommentList2.getSecVideoCover() : null);
            ((StartUpVideoView) _$_findCachedViewById(R$id.videoView)).setLooping(true);
            Context context2 = getContext();
            if (context2 != null) {
                ImageLoaderUtil.loadRecyclerThumbImage(context2, startUpVideoController.getThumb(), imageBean);
                ((StartUpVideoView) _$_findCachedViewById(R$id.videoView)).setUrl(str);
                ((StartUpVideoView) _$_findCachedViewById(R$id.videoView)).setVideoController(startUpVideoController);
                ((StartUpVideoView) _$_findCachedViewById(R$id.videoView)).setScreenScale(5);
                ((StartUpVideoView) _$_findCachedViewById(R$id.videoView)).start();
                return;
            }
            Intrinsics.throwNpe();
            throw null;
        }
        Intrinsics.throwNpe();
        throw null;
    }

    public final void onResume() {
        if (((StartUpVideoView) _$_findCachedViewById(R$id.videoView)) != null) {
            ((StartUpVideoView) _$_findCachedViewById(R$id.videoView)).resume();
        }
    }

    public final void onPause() {
        if (((StartUpVideoView) _$_findCachedViewById(R$id.videoView)) != null) {
            ((StartUpVideoView) _$_findCachedViewById(R$id.videoView)).pause();
        }
    }

    public final void onDestroy() {
        if (((StartUpVideoView) _$_findCachedViewById(R$id.videoView)) != null) {
            ((StartUpVideoView) _$_findCachedViewById(R$id.videoView)).release();
        }
    }
}
