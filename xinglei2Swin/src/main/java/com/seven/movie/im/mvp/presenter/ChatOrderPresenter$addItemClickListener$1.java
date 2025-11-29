package com.seven.movie.im.mvp.presenter;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.ad.service.PlayerBizService;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.im.service.ImageSelectCallBack;
import com.seven.movie.im.R;
import com.seven.movie.im.mvp.model.entity.req.MsgInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u000128\u0010\u0002\u001a4\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00060\u0006 \u0005*\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003¨\u0006\u00010\u0003¨\u0006\u00012\u000e\u0010\u0007\u001a\n \u0005*\u0004\u0018\u00010\b0\b2\u0006\u0010\t\u001a\u00020\nH\n¢\u0006\u0002\b\u000b"}, d2 = {"<anonymous>", "", "adapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "kotlin.jvm.PlatformType", "Lcom/chad/library/adapter/base/BaseViewHolder;", "view", "Landroid/view/View;", "position", "", "onItemChildClick"}, k = 3, mv = {1, 4, 0})
final class ChatOrderPresenter$addItemClickListener$1 implements BaseQuickAdapter$OnItemChildClickListener {
    final /* synthetic */ ChatOrderPresenter this$0;

    ChatOrderPresenter$addItemClickListener$1(ChatOrderPresenter chatOrderPresenter) {
        this.this$0 = chatOrderPresenter;
    }

    public final void onItemChildClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
        ChatOrderPresenter$addItemClickListener$1 chatOrderPresenter$addItemClickListener$1 = this;
        BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter2 = baseQuickAdapter;
        View view2 = view;
        int i2 = i;
        Intrinsics.checkNotNullExpressionValue(view2, "view");
        int id = view.getId();
        String str = "null cannot be cast to non-null type com.seven.movie.im.mvp.model.entity.req.MsgInfo";
        String str2 = "adapter";
        Object obj;
        MsgInfo msgInfo;
        if (id == R.id.iv_chat_me_msg_status) {
            Intrinsics.checkNotNullExpressionValue(baseQuickAdapter2, str2);
            obj = baseQuickAdapter.getData().get(i2);
            if (obj != null) {
                msgInfo = (MsgInfo) obj;
                if (msgInfo.getMsgSendStatus() == 3) {
                    chatOrderPresenter$addItemClickListener$1.this$0.setClickResetPosition(i2);
                    chatOrderPresenter$addItemClickListener$1.this$0.getMChatOrderMgr().sendMsg(msgInfo.toMsgOrderInfo(chatOrderPresenter$addItemClickListener$1.this$0.getWorkCode()));
                    return;
                }
                return;
            }
            throw new NullPointerException(str);
        }
        String str3 = "mRootView";
        String str4 = "null cannot be cast to non-null type kotlin.collections.MutableList<com.seven.movie.im.mvp.model.entity.req.MsgInfo>";
        String str5 = "";
        int i3 = 0;
        List data;
        Iterable<MsgInfo> arrayList;
        Object arrayList2;
        Object imgPath;
        ArrayList arrayList3;
        int size;
        int i4;
        String imgPath2;
        if (id == R.id.rciv_chat_me_img) {
            Intrinsics.checkNotNullExpressionValue(baseQuickAdapter2, str2);
            data = baseQuickAdapter.getData();
            if (data != null) {
                data = TypeIntrinsics.asMutableList(data);
                arrayList = new ArrayList();
                for (Object next : data) {
                    if ((((MsgInfo) next).getType() == 1 ? 1 : null) != null) {
                        arrayList.add(next);
                    }
                }
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                for (MsgInfo imgPath3 : arrayList) {
                    imgPath = imgPath3.getImgPath();
                    if (imgPath == null) {
                        imgPath = str5;
                    }
                    arrayList2.add(imgPath);
                }
                arrayList3 = new ArrayList();
                size = data.size();
                for (i4 = 0; i4 < size; i4++) {
                    if (((MsgInfo) data.get(i4)).getType() == 1) {
                        arrayList3.add(Integer.valueOf(i4));
                    }
                }
                obj = baseQuickAdapter.getData().get(i2);
                if (obj != null) {
                    imgPath2 = ((MsgInfo) obj).getImgPath();
                    id = 0;
                    for (Object next2 : arrayList2) {
                        int i5 = id + 1;
                        if (id < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        if (Intrinsics.areEqual((String) next2, imgPath2)) {
                            i3 = id;
                        }
                        id = i5;
                    }
                    View findViewById = view2.findViewById(R.id.rciv_chat_me_img);
                    Intrinsics.checkNotNullExpressionValue(findViewById, "view.findViewById(R.id.rciv_chat_me_img)");
                    final ImageView imageView = (ImageView) findViewById;
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(arrayList2.get(i3));
                    PopupWindowService access$getMPopupWindowService$p = ChatOrderPresenter.access$getMPopupWindowService$p(chatOrderPresenter$addItemClickListener$1.this$0);
                    IView access$getMRootView$p = ChatOrderPresenter.access$getMRootView$p(chatOrderPresenter$addItemClickListener$1.this$0);
                    Intrinsics.checkNotNullExpressionValue(access$getMRootView$p, str3);
                    access$getMPopupWindowService$p.largeImageViewerPopupView(access$getMRootView$p.getHActivity(), imageView, i3, arrayList4, false, new ImageSelectCallBack() {
                        @NotNull
                        public ImageView getCurrentImageView(int i) {
                            return imageView;
                        }
                    });
                    return;
                }
                throw new NullPointerException(str);
            }
            throw new NullPointerException(str4);
        }
        int i6 = R.id.rciv_chat_me_video;
        ImageView imageView2;
        PlayerBizService access$getMPlayerBizService$p;
        if (id == i6) {
            view2 = view2.findViewById(i6);
            Intrinsics.checkNotNullExpressionValue(view2, "view.findViewById(R.id.rciv_chat_me_video)");
            imageView2 = (ImageView) view2;
            Intrinsics.checkNotNullExpressionValue(baseQuickAdapter2, str2);
            obj = baseQuickAdapter.getData().get(i2);
            if (obj != null) {
                msgInfo = (MsgInfo) obj;
                access$getMPlayerBizService$p = ChatOrderPresenter.access$getMPlayerBizService$p(chatOrderPresenter$addItemClickListener$1.this$0);
                imgPath2 = msgInfo.getVodPath();
                if (imgPath2 == null) {
                    imgPath2 = str5;
                }
                access$getMPlayerBizService$p.showPlayerViewer(imgPath2, imageView2);
                return;
            }
            throw new NullPointerException(str);
        } else if (id == R.id.rciv_chat_from_img) {
            Intrinsics.checkNotNullExpressionValue(baseQuickAdapter2, str2);
            data = baseQuickAdapter.getData();
            if (data != null) {
                data = TypeIntrinsics.asMutableList(data);
                arrayList = new ArrayList();
                for (Object next3 : data) {
                    if ((((MsgInfo) next3).getType() == 1 ? 1 : null) != null) {
                        arrayList.add(next3);
                    }
                }
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                for (MsgInfo imgPath32 : arrayList) {
                    imgPath = imgPath32.getImgPath();
                    if (imgPath == null) {
                        imgPath = str5;
                    }
                    arrayList2.add(imgPath);
                }
                arrayList3 = new ArrayList();
                size = data.size();
                for (i4 = 0; i4 < size; i4++) {
                    if (((MsgInfo) data.get(i4)).getType() == 1) {
                        arrayList3.add(Integer.valueOf(i4));
                    }
                }
                obj = baseQuickAdapter.getData().get(i2);
                if (obj != null) {
                    imgPath2 = ((MsgInfo) obj).getImgPath();
                    id = 0;
                    for (Object next22 : arrayList2) {
                        i5 = id + 1;
                        if (id < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        if (Intrinsics.areEqual((String) next22, imgPath2)) {
                            i3 = id;
                        }
                        id = i5;
                    }
                    findViewById = view2.findViewById(R.id.rciv_chat_from_img);
                    Intrinsics.checkNotNullExpressionValue(findViewById, "view.findViewById(R.id.rciv_chat_from_img)");
                    imageView = (ImageView) findViewById;
                    arrayList4 = new ArrayList();
                    arrayList4.add(arrayList2.get(i3));
                    access$getMPopupWindowService$p = ChatOrderPresenter.access$getMPopupWindowService$p(chatOrderPresenter$addItemClickListener$1.this$0);
                    access$getMRootView$p = ChatOrderPresenter.access$getMRootView$p(chatOrderPresenter$addItemClickListener$1.this$0);
                    Intrinsics.checkNotNullExpressionValue(access$getMRootView$p, str3);
                    access$getMPopupWindowService$p.largeImageViewerPopupView(access$getMRootView$p.getHActivity(), imageView, i3, arrayList4, false, new ImageSelectCallBack() {
                        @NotNull
                        public ImageView getCurrentImageView(int i) {
                            return imageView;
                        }
                    });
                    return;
                }
                throw new NullPointerException(str);
            }
            throw new NullPointerException(str4);
        } else {
            i6 = R.id.rciv_chat_from_video;
            if (id == i6) {
                view2 = view2.findViewById(i6);
                Intrinsics.checkNotNullExpressionValue(view2, "view.findViewById(R.id.rciv_chat_from_video)");
                imageView2 = (ImageView) view2;
                Intrinsics.checkNotNullExpressionValue(baseQuickAdapter2, str2);
                obj = baseQuickAdapter.getData().get(i2);
                if (obj != null) {
                    msgInfo = (MsgInfo) obj;
                    access$getMPlayerBizService$p = ChatOrderPresenter.access$getMPlayerBizService$p(chatOrderPresenter$addItemClickListener$1.this$0);
                    imgPath2 = msgInfo.getVodPath();
                    if (imgPath2 == null) {
                        imgPath2 = str5;
                    }
                    access$getMPlayerBizService$p.showPlayerViewer(imgPath2, imageView2);
                    return;
                }
                throw new NullPointerException(str);
            }
        }
    }
}
