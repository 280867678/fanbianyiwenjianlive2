package com.seven.movie.commonres.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.R;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0006J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/seven/movie/commonres/utils/LayoutToBitmapUtils;", "", "()V", "convertViewToBitmap", "Landroid/graphics/Bitmap;", "view", "Landroid/view/View;", "getViewBitmap", "v", "identifyCardViewToBitmap", "context", "Landroid/content/Context;", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class LayoutToBitmapUtils {
    public static final LayoutToBitmapUtils INSTANCE = new LayoutToBitmapUtils();

    private LayoutToBitmapUtils() {
    }

    @Nullable
    public final Bitmap getViewBitmap(@NotNull View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        v.clearFocus();
        v.setPressed(false);
        boolean willNotCacheDrawing = v.willNotCacheDrawing();
        v.setWillNotCacheDrawing(false);
        int drawingCacheBackgroundColor = v.getDrawingCacheBackgroundColor();
        v.setDrawingCacheBackgroundColor(0);
        if (drawingCacheBackgroundColor != 0) {
            v.destroyDrawingCache();
        }
        v.buildDrawingCache();
        Bitmap drawingCache = v.getDrawingCache();
        if (drawingCache == null) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(drawingCache);
        v.destroyDrawingCache();
        v.setWillNotCacheDrawing(willNotCacheDrawing);
        v.setDrawingCacheBackgroundColor(drawingCacheBackgroundColor);
        return createBitmap;
    }

    @NotNull
    public final Bitmap identifyCardViewToBitmap(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        SessionManager sessionManager2 = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager2, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager2.getSessionBrand();
        String str = null;
        LinearLayout lllayout = (LinearLayout) LayoutInflater.from(context).inflate(R.layout.view_identify_card, (ViewGroup) null, false).findViewById(R.id.ll_layout);
        TextView tv_title = (TextView) lllayout.findViewById(R.id.tv_title);
        TextView tv_invitation_code = (TextView) lllayout.findViewById(R.id.tv_invitation_code);
        TextView tv_websize = (TextView) lllayout.findViewById(R.id.tv_websize);
        ImageView imageView = (ImageView) lllayout.findViewById(R.id.iv_qr);
        Intrinsics.checkNotNullExpressionValue(tv_title, "tv_title");
        tv_title.setText(Intrinsics.stringPlus(sessionBrand != null ? sessionBrand.getName() : null, "身份卡"));
        Intrinsics.checkNotNullExpressionValue(tv_invitation_code, "tv_invitation_code");
        StringBuilder sb = new StringBuilder();
        sb.append("邀请码：");
        sb.append(sessionUser != null ? sessionUser.getInvitationCode() : null);
        tv_invitation_code.setText(sb.toString());
        Intrinsics.checkNotNullExpressionValue(tv_websize, "tv_websize");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("官网：");
        Intrinsics.checkNotNull(sessionBrand);
        sb2.append(sessionBrand.getH5Url());
        tv_websize.setText(sb2.toString());
        if (sessionUser != null) {
            str = sessionUser.getHandleIdentifyCard();
        }
        imageView.setImageBitmap(QRCode.createQRWhiteBgCode(str, (int) DeviceUtils.dpToPixel(context, 180.0f)));
        Intrinsics.checkNotNullExpressionValue(lllayout, "lllayout");
        return convertViewToBitmap(lllayout);
    }

    private final Bitmap convertViewToBitmap(View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        Bitmap bitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(bitmap));
        Intrinsics.checkNotNullExpressionValue(bitmap, "bitmap");
        return bitmap;
    }
}
