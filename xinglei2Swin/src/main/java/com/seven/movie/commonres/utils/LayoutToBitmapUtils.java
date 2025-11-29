package com.seven.movie.commonres.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.MeasureSpec;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonservice.cache.entity.ISessionBrand;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0006J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/seven/movie/commonres/utils/LayoutToBitmapUtils;", "", "()V", "convertViewToBitmap", "Landroid/graphics/Bitmap;", "view", "Landroid/view/View;", "getViewBitmap", "v", "identifyCardViewToBitmap", "context", "Landroid/content/Context;", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class LayoutToBitmapUtils {
    public static final LayoutToBitmapUtils INSTANCE = new LayoutToBitmapUtils();

    private LayoutToBitmapUtils() {
    }

    @Nullable
    public final Bitmap getViewBitmap(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "v");
        view.clearFocus();
        view.setPressed(false);
        boolean willNotCacheDrawing = view.willNotCacheDrawing();
        view.setWillNotCacheDrawing(false);
        int drawingCacheBackgroundColor = view.getDrawingCacheBackgroundColor();
        view.setDrawingCacheBackgroundColor(0);
        if (drawingCacheBackgroundColor != 0) {
            view.destroyDrawingCache();
        }
        view.buildDrawingCache();
        Bitmap drawingCache = view.getDrawingCache();
        if (drawingCache == null) {
            return null;
        }
        drawingCache = Bitmap.createBitmap(drawingCache);
        view.destroyDrawingCache();
        view.setWillNotCacheDrawing(willNotCacheDrawing);
        view.setDrawingCacheBackgroundColor(drawingCacheBackgroundColor);
        return drawingCache;
    }

    @NotNull
    public final Bitmap identifyCardViewToBitmap(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ISessionUser iSessionUser = SessionManager.getDefault();
        String str = "MMKVSessionManager.getDefault()";
        Intrinsics.checkNotNullExpressionValue(iSessionUser, str);
        SessionUser sessionUser = iSessionUser.getSessionUser();
        ISessionBrand iSessionBrand = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionBrand, str);
        SessionBrand sessionBrand = iSessionBrand.getSessionBrand();
        String str2 = null;
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(context).inflate(R$layout.view_identify_card, null, false).findViewById(R$id.ll_layout);
        TextView textView = (TextView) linearLayout.findViewById(R$id.tv_title);
        TextView textView2 = (TextView) linearLayout.findViewById(R$id.tv_invitation_code);
        TextView textView3 = (TextView) linearLayout.findViewById(R$id.tv_websize);
        ImageView imageView = (ImageView) linearLayout.findViewById(R$id.iv_qr);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_title");
        textView.setText(Intrinsics.stringPlus(sessionBrand != null ? sessionBrand.getName() : null, "身份卡"));
        Intrinsics.checkNotNullExpressionValue(textView2, "tv_invitation_code");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("邀请码：");
        stringBuilder.append(sessionUser != null ? sessionUser.getInvitationCode() : null);
        textView2.setText(stringBuilder.toString());
        Intrinsics.checkNotNullExpressionValue(textView3, "tv_websize");
        stringBuilder = new StringBuilder();
        stringBuilder.append("官网：");
        Intrinsics.checkNotNull(sessionBrand);
        stringBuilder.append(sessionBrand.getH5Url());
        textView3.setText(stringBuilder.toString());
        if (sessionUser != null) {
            str2 = sessionUser.getHandleIdentifyCard();
        }
        imageView.setImageBitmap(QRCode.createQRWhiteBgCode(str2, (int) DeviceUtils.dpToPixel(context, 180.0f)));
        Intrinsics.checkNotNullExpressionValue(linearLayout, "lllayout");
        return convertViewToBitmap(linearLayout);
    }

    private final Bitmap convertViewToBitmap(View view) {
        view.measure(MeasureSpec.makeMeasureSpec(0, 0), MeasureSpec.makeMeasureSpec(0, 0));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Config.ARGB_8888);
        view.draw(new Canvas(createBitmap));
        Intrinsics.checkNotNullExpressionValue(createBitmap, "bitmap");
        return createBitmap;
    }
}
