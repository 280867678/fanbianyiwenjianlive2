package com.tencent.qcloud.tim.uikit.component.gatherimage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.widget.ImageView;
import com.tencent.qcloud.tim.uikit.C4267R;
import com.tencent.qcloud.tim.uikit.component.picture.imageEngine.impl.GlideEngine;
import com.tencent.qcloud.tim.uikit.utils.MD5Utils;
import com.tencent.qcloud.tim.uikit.utils.ThreadHelper;
import java.io.File;
import java.util.List;
import java.util.concurrent.ExecutionException;

/* loaded from: classes.dex */
public class TeamHeadSynthesizer implements Synthesizer {
    String currentTargetID;
    ImageView imageView;
    boolean loadOk;
    private int mColumnCount;
    Context mContext;
    private int mRowCount;
    int maxHeight;
    int maxWidth;
    MultiImageData multiImageData;
    int targetImageSize;
    int bgColor = Color.parseColor("#cfd3d8");
    private String mImageId = "";
    private final String SP_IMAGE = "conversation_group_face";
    Callback callback = new Callback() { // from class: com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer.1
        @Override // com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer.Callback
        public void onCall(Object obj, String str, boolean z) {
            if (TextUtils.equals(TeamHeadSynthesizer.this.currentTargetID, str)) {
                if (obj instanceof File) {
                    if (z) {
                        TeamHeadSynthesizer.this.loadOk = true;
                    }
                    TeamHeadSynthesizer.this.imageView.setImageBitmap(BitmapFactory.decodeFile(((File) obj).getAbsolutePath()));
                } else if (obj instanceof Bitmap) {
                    if (z) {
                        TeamHeadSynthesizer.this.loadOk = true;
                    }
                    TeamHeadSynthesizer.this.imageView.setImageBitmap((Bitmap) obj);
                }
            }
        }
    };
    private int mGap = 6;

    /* loaded from: classes.dex */
    interface Callback {
        void onCall(Object obj, String str, boolean z);
    }

    public TeamHeadSynthesizer(Context context, ImageView imageView) {
        this.mContext = context;
        this.imageView = imageView;
        init();
    }

    private void init() {
        this.multiImageData = new MultiImageData();
    }

    public int getMaxWidth() {
        return this.maxWidth;
    }

    public void setMaxWidthHeight(int i, int i2) {
        this.maxWidth = i;
        this.maxHeight = i2;
    }

    public int getMaxHeight() {
        return this.maxHeight;
    }

    public MultiImageData getMultiImageData() {
        return this.multiImageData;
    }

    public int getDefaultImage() {
        return this.multiImageData.getDefaultImageResId();
    }

    public void setDefaultImage(int i) {
        this.multiImageData.setDefaultImageResId(i);
    }

    public int getBgColor() {
        return this.bgColor;
    }

    public void setBgColor(int i) {
        this.bgColor = i;
    }

    public int getGap() {
        return this.mGap;
    }

    public void setGap(int i) {
        this.mGap = i;
    }

    protected int[] calculateGridParam(int i) {
        int[] iArr = new int[2];
        if (i < 3) {
            iArr[0] = 1;
            iArr[1] = i;
        } else if (i <= 4) {
            iArr[0] = 2;
            iArr[1] = 2;
        } else {
            iArr[0] = (i / 3) + (i % 3 == 0 ? 0 : 1);
            iArr[1] = 3;
        }
        return iArr;
    }

    @Override // com.tencent.qcloud.tim.uikit.component.gatherimage.Synthesizer
    public Bitmap synthesizeImageList() {
        Bitmap createBitmap = Bitmap.createBitmap(this.maxWidth, this.maxHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawDrawable(canvas);
        canvas.save();
        canvas.restore();
        return createBitmap;
    }

    @Override // com.tencent.qcloud.tim.uikit.component.gatherimage.Synthesizer
    public boolean asyncLoadImageList() {
        List<Object> imageUrls = this.multiImageData.getImageUrls();
        for (int i = 0; i < imageUrls.size(); i++) {
            Bitmap decodeResource = BitmapFactory.decodeResource(this.mContext.getResources(), C4267R.C4268drawable.default_user_icon);
            try {
                this.multiImageData.putBitmap(asyncLoadImage(imageUrls.get(i), this.targetImageSize), i);
            } catch (InterruptedException e) {
                e.printStackTrace();
                this.multiImageData.putBitmap(decodeResource, i);
            } catch (ExecutionException e2) {
                e2.printStackTrace();
                this.multiImageData.putBitmap(decodeResource, i);
            }
        }
        return true;
    }

    @Override // com.tencent.qcloud.tim.uikit.component.gatherimage.Synthesizer
    public void drawDrawable(Canvas canvas) {
        int i;
        double d;
        int i2;
        canvas.drawColor(this.bgColor);
        int size = this.multiImageData.size();
        int i3 = this.maxHeight;
        int i4 = this.mGap;
        int i5 = (i3 + i4) / 2;
        int i6 = (i3 - i4) / 2;
        int i7 = this.maxWidth;
        int i8 = (i7 + i4) / 2;
        int i9 = (i7 - i4) / 2;
        int i10 = (i3 - this.targetImageSize) / 2;
        int i11 = 0;
        while (i11 < size) {
            int i12 = this.mColumnCount;
            int i13 = i11 / i12;
            int i14 = i11 % i12;
            double d2 = this.targetImageSize;
            if (i12 == 1) {
                i = i5;
                d = i14 + 0.5d;
            } else {
                i = i5;
                d = i14;
            }
            int i15 = (int) ((d2 * d) + (this.mGap * (i14 + 1)));
            int i16 = (int) ((this.targetImageSize * (this.mColumnCount == 1 ? i13 + 0.5d : i13)) + (this.mGap * (i13 + 1)));
            int i17 = this.targetImageSize;
            int i18 = i15 + i17;
            int i19 = i16 + i17;
            Bitmap bitmap = this.multiImageData.getBitmap(i11);
            if (size == 1) {
                drawBitmapAtPosition(canvas, i15, i16, i18, i19, bitmap);
                i2 = i11;
            } else if (size == 2) {
                drawBitmapAtPosition(canvas, i15, i10, i18, i10 + this.targetImageSize, bitmap);
                i2 = i11;
            } else if (size == 3) {
                if (i11 == 0) {
                    drawBitmapAtPosition(canvas, i10, i16, i10 + this.targetImageSize, i19, bitmap);
                    i2 = i11;
                } else {
                    int i20 = this.mGap;
                    int i21 = this.targetImageSize;
                    drawBitmapAtPosition(canvas, ((i11 - 1) * i21) + (i20 * i11), i, (i20 * i11) + (i21 * i11), i + i21, bitmap);
                    i2 = i11;
                }
            } else if (size == 4) {
                drawBitmapAtPosition(canvas, i15, i16, i18, i19, bitmap);
                i2 = i11;
            } else if (size == 5) {
                if (i11 == 0) {
                    int i22 = this.targetImageSize;
                    drawBitmapAtPosition(canvas, i9 - i22, i9 - i22, i9, i9, bitmap);
                    i2 = i11;
                } else if (i11 == 1) {
                    int i23 = this.targetImageSize;
                    drawBitmapAtPosition(canvas, i8, i9 - i23, i8 + i23, i9, bitmap);
                    i2 = i11;
                } else {
                    int i24 = this.mGap;
                    int i25 = i11 - 1;
                    int i26 = this.targetImageSize;
                    drawBitmapAtPosition(canvas, ((i11 - 2) * i26) + (i24 * i25), i, (i24 * i25) + (i25 * i26), i + i26, bitmap);
                    i2 = i11;
                }
            } else if (size == 6) {
                if (i11 < 3) {
                    int i27 = this.mGap;
                    int i28 = i11 + 1;
                    int i29 = this.targetImageSize;
                    drawBitmapAtPosition(canvas, (i27 * i28) + (i29 * i11), i6 - i29, (i27 * i28) + (i29 * i28), i6, bitmap);
                    i2 = i11;
                } else {
                    int i30 = this.mGap;
                    int i31 = i11 - 2;
                    int i32 = this.targetImageSize;
                    drawBitmapAtPosition(canvas, ((i11 - 3) * i32) + (i30 * i31), i, (i30 * i31) + (i31 * i32), i + i32, bitmap);
                    i2 = i11;
                }
            } else if (size == 7) {
                if (i11 == 0) {
                    int i33 = this.mGap;
                    int i34 = this.targetImageSize;
                    drawBitmapAtPosition(canvas, i10, i33, i10 + i34, i33 + i34, bitmap);
                    i2 = i11;
                } else if (i11 <= 0 || i11 >= 4) {
                    int i35 = this.mGap;
                    int i36 = i11 - 3;
                    int i37 = this.targetImageSize;
                    drawBitmapAtPosition(canvas, ((i11 - 4) * i37) + (i35 * i36), i + (i37 / 2), (i35 * i36) + (i36 * i37), i + (i37 / 2) + i37, bitmap);
                    i2 = i11;
                } else {
                    int i38 = this.mGap;
                    int i39 = this.targetImageSize;
                    drawBitmapAtPosition(canvas, ((i11 - 1) * i39) + (i38 * i11), i10, (i38 * i11) + (i39 * i11), i10 + i39, bitmap);
                    i2 = i11;
                }
            } else if (size != 8) {
                i2 = i11;
                if (size == 9) {
                    drawBitmapAtPosition(canvas, i15, i16, i18, i19, bitmap);
                }
            } else if (i11 == 0) {
                int i40 = this.targetImageSize;
                int i41 = this.mGap;
                drawBitmapAtPosition(canvas, i9 - i40, i41, i9, i41 + i40, bitmap);
                i2 = i11;
            } else if (i11 == 1) {
                int i42 = this.mGap;
                int i43 = this.targetImageSize;
                drawBitmapAtPosition(canvas, i8, i42, i8 + i43, i42 + i43, bitmap);
                i2 = i11;
            } else if (i11 <= 1 || i11 >= 5) {
                int i44 = this.mGap;
                int i45 = i11 - 4;
                int i46 = this.targetImageSize;
                drawBitmapAtPosition(canvas, ((i11 - 5) * i46) + (i44 * i45), i + (i46 / 2), (i44 * i45) + (i45 * i46), i + (i46 / 2) + i46, bitmap);
                i2 = i11;
            } else {
                int i47 = this.mGap;
                int i48 = i11 - 1;
                int i49 = this.targetImageSize;
                drawBitmapAtPosition(canvas, ((i11 - 2) * i49) + (i47 * i48), i10, (i47 * i48) + (i48 * i49), i10 + i49, bitmap);
                i2 = i11;
            }
            i11 = i2 + 1;
            i5 = i;
        }
    }

    public void drawBitmapAtPosition(Canvas canvas, int i, int i2, int i3, int i4, Bitmap bitmap) {
        if (bitmap == null && this.multiImageData.getDefaultImageResId() > 0) {
            bitmap = BitmapFactory.decodeResource(this.mContext.getResources(), this.multiImageData.getDefaultImageResId());
        }
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, (Rect) null, new Rect(i, i2, i3, i4), (Paint) null);
        }
    }

    private Bitmap asyncLoadImage(Object obj, int i) throws ExecutionException, InterruptedException {
        return GlideEngine.loadBitmap(obj, i);
    }

    public void setImageId(String str) {
        this.mImageId = str;
    }

    public void load() {
        if (this.multiImageData.size() == 0) {
            this.imageView.setImageResource(getDefaultImage());
        } else if (this.multiImageData.size() == 1) {
            GlideEngine.loadImage(this.imageView, this.multiImageData.getImageUrls().get(0));
        } else {
            String buildTargetSynthesizedId = buildTargetSynthesizedId();
            if (!this.loadOk || this.imageView.getDrawable() == null || !TextUtils.equals(this.currentTargetID, buildTargetSynthesizedId)) {
                this.currentTargetID = buildTargetSynthesizedId;
                int[] calculateGridParam = calculateGridParam(this.multiImageData.size());
                this.mRowCount = calculateGridParam[0];
                this.mColumnCount = calculateGridParam[1];
                int i = this.maxWidth;
                int i2 = this.mColumnCount;
                int i3 = i - ((i2 + 1) * this.mGap);
                if (i2 == 1) {
                    i2 = 2;
                }
                this.targetImageSize = i3 / i2;
                ThreadHelper.INST.execute(new Runnable() { // from class: com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer.2
                    /* JADX WARN: Code restructure failed: missing block: B:9:0x004b, code lost:
                        if (r2.outHeight > 0) goto L_0x004f;
                     */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public void run() {
                        /*
                            r8 = this;
                            com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer r0 = com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer.this
                            java.lang.String r0 = r0.currentTargetID
                            com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer r1 = com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer.this
                            android.content.Context r1 = r1.mContext
                            java.io.File r1 = r1.getFilesDir()
                            r1.getAbsolutePath()
                            java.io.File r1 = new java.io.File
                            java.lang.StringBuilder r2 = new java.lang.StringBuilder
                            r2.<init>()
                            java.lang.String r3 = com.tencent.qcloud.tim.uikit.utils.TUIKitConstants.IMAGE_BASE_DIR
                            r2.append(r3)
                            com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer r3 = com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer.this
                            java.lang.String r3 = r3.currentTargetID
                            r2.append(r3)
                            java.lang.String r2 = r2.toString()
                            r1.<init>(r2)
                            boolean r2 = r1.exists()
                            r3 = 1
                            r4 = 0
                            if (r2 == 0) goto L_0x004e
                            boolean r2 = r1.isFile()
                            if (r2 == 0) goto L_0x004e
                            android.graphics.BitmapFactory$Options r2 = new android.graphics.BitmapFactory$Options
                            r2.<init>()
                            r2.inJustDecodeBounds = r3
                            java.lang.String r5 = r1.getPath()
                            android.graphics.BitmapFactory.decodeFile(r5, r2)
                            int r5 = r2.outWidth
                            if (r5 <= 0) goto L_0x004e
                            int r2 = r2.outHeight
                            if (r2 <= 0) goto L_0x004e
                            goto L_0x004f
                        L_0x004e:
                            r3 = 0
                        L_0x004f:
                            if (r3 != 0) goto L_0x00b0
                            com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer r2 = com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer.this
                            boolean r2 = r2.asyncLoadImageList()
                            com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer r3 = com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer.this
                            android.graphics.Bitmap r3 = r3.synthesizeImageList()
                            if (r2 == 0) goto L_0x00a3
                            com.tencent.qcloud.tim.uikit.utils.ImageUtil.storeBitmap(r1, r3)
                            com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer r5 = com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer.this
                            java.lang.String r5 = com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer.access$000(r5)
                            boolean r5 = android.text.TextUtils.isEmpty(r5)
                            if (r5 != 0) goto L_0x00a3
                            android.content.Context r5 = com.tencent.qcloud.tim.uikit.TUIKit.getAppContext()
                            java.lang.StringBuilder r6 = new java.lang.StringBuilder
                            r6.<init>()
                            com.tencent.imsdk.TIMManager r7 = com.tencent.imsdk.TIMManager.getInstance()
                            java.lang.String r7 = r7.getLoginUser()
                            r6.append(r7)
                            java.lang.String r7 = "conversation_group_face"
                            r6.append(r7)
                            java.lang.String r6 = r6.toString()
                            android.content.SharedPreferences r4 = r5.getSharedPreferences(r6, r4)
                            android.content.SharedPreferences$Editor r4 = r4.edit()
                            com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer r5 = com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer.this
                            java.lang.String r5 = com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer.access$000(r5)
                            java.lang.String r1 = r1.getAbsolutePath()
                            r4.putString(r5, r1)
                            r4.apply()
                        L_0x00a3:
                            com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer r1 = com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer.this
                            android.widget.ImageView r1 = r1.imageView
                            com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer$2$1 r4 = new com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer$2$1
                            r4.<init>()
                            r1.post(r4)
                            goto L_0x00bc
                        L_0x00b0:
                            com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer r2 = com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer.this
                            android.widget.ImageView r2 = r2.imageView
                            com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer$2$2 r3 = new com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer$2$2
                            r3.<init>()
                            r2.post(r3)
                        L_0x00bc:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qcloud.tim.uikit.component.gatherimage.TeamHeadSynthesizer.RunnableC42992.run():void");
                    }
                });
            }
        }
    }

    public String buildTargetSynthesizedId() {
        int size = this.multiImageData.size();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < size; i++) {
            Object obj = this.multiImageData.getImageUrls().get(i);
            stringBuffer.append(i + "" + obj);
        }
        return MD5Utils.getMD5String(stringBuffer.toString());
    }
}
