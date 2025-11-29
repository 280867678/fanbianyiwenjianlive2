package com.one.tomato.mvp.ui.post.controller;

import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.broccoli.bh.R;
import com.dueeeke.videoplayer.player.IjkVideoView;
import com.one.tomato.entity.PostList;
import com.one.tomato.utils.LogUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.anko.AnkoAsyncContext;
import org.jetbrains.anko.AsyncKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PostEvenOneTabVideoListManger.kt */
/* loaded from: classes3.dex */
public final class PostEvenOneTabVideoListManger$autoPostVideoPlay$1 extends Lambda implements Function1<AnkoAsyncContext<PostEvenOneTabVideoListManger>, Unit> {
    final /* synthetic */ RecyclerView $view;
    final /* synthetic */ PostEvenOneTabVideoListManger this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostEvenOneTabVideoListManger$autoPostVideoPlay$1(PostEvenOneTabVideoListManger postEvenOneTabVideoListManger, RecyclerView recyclerView) {
        super(1);
        this.this$0 = postEvenOneTabVideoListManger;
        this.$view = recyclerView;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PostEvenOneTabVideoListManger.kt */
    /* renamed from: com.one.tomato.mvp.ui.post.controller.PostEvenOneTabVideoListManger$autoPostVideoPlay$1$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static final class AnonymousClass1 extends Lambda implements Function1<PostEvenOneTabVideoListManger, Unit> {
        final /* synthetic */ Ref$ObjectRef $map;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Ref$ObjectRef ref$ObjectRef) {
            super(1);
            this.$map = ref$ObjectRef;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PostEvenOneTabVideoListManger postEvenOneTabVideoListManger) {
            invoke2(postEvenOneTabVideoListManger);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2(PostEvenOneTabVideoListManger it2) {
            Float max;
            FrameLayout frameLayout;
            PostList postList;
            Intrinsics.checkParameterIsNotNull(it2, "it");
            if (((Map) this.$map.element).isEmpty()) {
                PostEvenOneTabVideoListManger$autoPostVideoPlay$1.this.this$0.release();
                return;
            }
            LogUtil.e("yan", ((Map) this.$map.element).toString());
            max = CollectionsKt___CollectionsKt.max(((Map) this.$map.element).keySet());
            LogUtil.e("yan", max);
            Integer num = (Integer) ((Map) this.$map.element).get(max);
            RecyclerView.ViewHolder findViewHolderForAdapterPosition = num != null ? PostEvenOneTabVideoListManger$autoPostVideoPlay$1.this.$view.findViewHolderForAdapterPosition(num.intValue()) : null;
            if (findViewHolderForAdapterPosition != null && (frameLayout = (FrameLayout) findViewHolderForAdapterPosition.itemView.findViewById(R.id.fram_ijkplay_view)) != null && frameLayout.getVisibility() != 0) {
                PostEvenOneTabVideoListManger$autoPostVideoPlay$1.this.this$0.release();
                IjkVideoView ijkPlayInstance = PostEvenOneTabVideoListManger$autoPostVideoPlay$1.this.this$0.getIjkPlayInstance();
                if (ijkPlayInstance != null && (postList = (PostList) frameLayout.getTag(R.id.video_list_item_id)) != null) {
                    ImageView imgageView = (ImageView) findViewHolderForAdapterPosition.itemView.findViewById(R.id.image_video_cove);
                    ImageView imagePlay = (ImageView) findViewHolderForAdapterPosition.itemView.findViewById(R.id.image_video_play);
                    TextView tv_video_time = (TextView) findViewHolderForAdapterPosition.itemView.findViewById(R.id.tv_video_time);
                    Intrinsics.checkExpressionValueIsNotNull(imgageView, "imgageView");
                    if (imgageView.getDrawable() != null) {
                        PostEvenOneTabVideoListManger$autoPostVideoPlay$1.this.this$0.setThumbImage(imgageView.getDrawable());
                    }
                    PostEvenOneTabVideoListManger$autoPostVideoPlay$1.this.this$0.startVideo(postList, "帖子列表");
                    Intrinsics.checkExpressionValueIsNotNull(imagePlay, "imagePlay");
                    imagePlay.setVisibility(8);
                    imgageView.setVisibility(8);
                    Intrinsics.checkExpressionValueIsNotNull(tv_video_time, "tv_video_time");
                    tv_video_time.setVisibility(8);
                    frameLayout.setVisibility(0);
                    frameLayout.addView(ijkPlayInstance);
                }
            }
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AnkoAsyncContext<PostEvenOneTabVideoListManger> ankoAsyncContext) {
        invoke2(ankoAsyncContext);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.LinkedHashMap, T] */
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(AnkoAsyncContext<PostEvenOneTabVideoListManger> receiver) {
        Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
        RecyclerView.LayoutManager layoutManager = this.$view.getLayoutManager();
        if (layoutManager != null) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = new LinkedHashMap();
            if (findFirstVisibleItemPosition <= findLastVisibleItemPosition) {
                while (true) {
                    RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.$view.findViewHolderForAdapterPosition(findFirstVisibleItemPosition);
                    if (!(findViewHolderForAdapterPosition == null || ((FrameLayout) findViewHolderForAdapterPosition.itemView.findViewById(R.id.fram_ijkplay_view)) == null)) {
                        View view = findViewHolderForAdapterPosition.itemView;
                        Intrinsics.checkExpressionValueIsNotNull(view, "viewHold.itemView");
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        view.getLocationOnScreen(iArr);
                        this.$view.getLocationOnScreen(iArr2);
                        int i = iArr[1] - iArr2[1];
                        if (i < 0) {
                            float height = ((view.getHeight() + i) * 100) / view.getHeight();
                            if (height > 50) {
                                ((Map) ref$ObjectRef.element).put(Float.valueOf(height), Integer.valueOf(findFirstVisibleItemPosition));
                            }
                        } else if (view.getHeight() + i < this.$view.getHeight()) {
                            ((Map) ref$ObjectRef.element).put(Float.valueOf(100.0f), Integer.valueOf(findFirstVisibleItemPosition));
                        } else {
                            float height2 = ((this.$view.getHeight() - i) * 100) / view.getHeight();
                            if (height2 > 40.0f) {
                                ((Map) ref$ObjectRef.element).put(Float.valueOf(height2), Integer.valueOf(findFirstVisibleItemPosition));
                            }
                        }
                    }
                    if (findFirstVisibleItemPosition == findLastVisibleItemPosition) {
                        break;
                    }
                    findFirstVisibleItemPosition++;
                }
            }
            AsyncKt.uiThread(receiver, new AnonymousClass1(ref$ObjectRef));
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.support.v7.widget.LinearLayoutManager");
    }
}
