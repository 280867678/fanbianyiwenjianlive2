package com.luck.picture.lib.model;

import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.listener.OnQueryDataResultListener;
import com.luck.picture.lib.thread.PictureThreadUtils$SimpleTask;
import java.util.List;

class LocalMediaPageLoader$2 extends PictureThreadUtils$SimpleTask<List<LocalMediaFolder>> {
    final /* synthetic */ LocalMediaPageLoader this$0;
    final /* synthetic */ OnQueryDataResultListener val$listener;

    public java.util.List<com.luck.picture.lib.entity.LocalMediaFolder> doInBackground() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxRuntimeException: Can't find block by offset: 0x01db in list []
	at jadx.core.utils.BlockUtils.getBlockByOffset(BlockUtils.java:43)
	at jadx.core.dex.instructions.IfNode.initBlocks(IfNode.java:60)
	at jadx.core.dex.visitors.blocksmaker.BlockFinish.initBlocksInIfNodes(BlockFinish.java:48)
	at jadx.core.dex.visitors.blocksmaker.BlockFinish.visit(BlockFinish.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r17 = this;
        r1 = r17;
        r0 = r1.this$0;
        r0 = com.luck.picture.lib.model.LocalMediaPageLoader.access$400(r0);
        r2 = r0.getContentResolver();
        r3 = com.luck.picture.lib.model.LocalMediaPageLoader.access$000();
        r0 = com.luck.picture.lib.tools.SdkVersionUtils.checkedAndroid_Q();
        if (r0 == 0) goto L_0x001b;
    L_0x0016:
        r0 = com.luck.picture.lib.model.LocalMediaPageLoader.access$800();
        goto L_0x001f;
    L_0x001b:
        r0 = com.luck.picture.lib.model.LocalMediaPageLoader.access$900();
    L_0x001f:
        r4 = r0;
        r0 = r1.this$0;
        r5 = com.luck.picture.lib.model.LocalMediaPageLoader.access$1000(r0);
        r0 = r1.this$0;
        r6 = com.luck.picture.lib.model.LocalMediaPageLoader.access$1100(r0);
        r7 = "_id DESC";
        r2 = r2.query(r3, r4, r5, r6, r7);
        if (r2 == 0) goto L_0x01e8;
    L_0x0034:
        r0 = r2.getCount();	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r3 = new java.util.ArrayList;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r3.<init>();	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        if (r0 <= 0) goto L_0x01e8;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
    L_0x003f:
        r0 = com.luck.picture.lib.tools.SdkVersionUtils.checkedAndroid_Q();	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r4 = "bucket_display_name";
        r5 = 0;
        r6 = "bucket_id";
        if (r0 == 0) goto L_0x00f5;
    L_0x004a:
        r0 = new java.util.HashMap;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r0.<init>();	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
    L_0x004f:
        r7 = r2.moveToNext();	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        if (r7 == 0) goto L_0x0081;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
    L_0x0055:
        r7 = r2.getColumnIndex(r6);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r7 = r2.getLong(r7);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r9 = java.lang.Long.valueOf(r7);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r9 = r0.get(r9);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r9 = (java.lang.Long) r9;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r10 = 1;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        if (r9 != 0) goto L_0x0070;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
    L_0x006b:
        r9 = java.lang.Long.valueOf(r10);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        goto L_0x0079;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
    L_0x0070:
        r12 = r9.longValue();	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r12 = r12 + r10;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r9 = java.lang.Long.valueOf(r12);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
    L_0x0079:
        r7 = java.lang.Long.valueOf(r7);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r0.put(r7, r9);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        goto L_0x004f;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
    L_0x0081:
        r7 = r2.moveToFirst();	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        if (r7 == 0) goto L_0x00f2;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
    L_0x0087:
        r7 = new java.util.HashSet;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r7.<init>();	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r8 = 0;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
    L_0x008d:
        r9 = r2.getColumnIndex(r6);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r9 = r2.getLong(r9);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r11 = java.lang.Long.valueOf(r9);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r11 = r7.contains(r11);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        if (r11 == 0) goto L_0x00a0;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
    L_0x009f:
        goto L_0x00eb;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
    L_0x00a0:
        r11 = new com.luck.picture.lib.entity.LocalMediaFolder;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r11.<init>();	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r11.setBucketId(r9);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r12 = r2.getColumnIndex(r4);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r12 = r2.getString(r12);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r13 = java.lang.Long.valueOf(r9);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r13 = r0.get(r13);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r13 = (java.lang.Long) r13;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r13 = r13.longValue();	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r15 = "_id";	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r15 = r2.getColumnIndex(r15);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r15 = r2.getLong(r15);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r11.setName(r12);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r12 = java.lang.Long.valueOf(r13);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r12 = com.luck.picture.lib.tools.ValueOf.toInt(r12);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r11.setImageNum(r12);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r12 = com.luck.picture.lib.model.LocalMediaPageLoader.access$500(r15);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r11.setFirstImagePath(r12);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r3.add(r11);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r9 = java.lang.Long.valueOf(r9);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r7.add(r9);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r8 = (long) r8;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r8 = r8 + r13;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r9 = (int) r8;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r8 = r9;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
    L_0x00eb:
        r9 = r2.moveToNext();	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        if (r9 != 0) goto L_0x008d;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
    L_0x00f1:
        goto L_0x00f3;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
    L_0x00f2:
        r8 = 0;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
    L_0x00f3:
        r0 = r8;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        goto L_0x0138;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
    L_0x00f5:
        r2.moveToFirst();	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r0 = 0;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
    L_0x00f9:
        r7 = new com.luck.picture.lib.entity.LocalMediaFolder;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r7.<init>();	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r8 = r2.getColumnIndex(r6);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r8 = r2.getLong(r8);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r10 = r2.getColumnIndex(r4);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r10 = r2.getString(r10);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r11 = "count";	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r11 = r2.getColumnIndex(r11);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r11 = r2.getInt(r11);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r7.setBucketId(r8);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r8 = "_data";	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r8 = r2.getColumnIndex(r8);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r8 = r2.getString(r8);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r7.setFirstImagePath(r8);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r7.setName(r10);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r7.setImageNum(r11);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r3.add(r7);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r0 = r0 + r11;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r7 = r2.moveToNext();	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        if (r7 != 0) goto L_0x00f9;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
    L_0x0138:
        r4 = r1.this$0;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        com.luck.picture.lib.model.LocalMediaPageLoader.access$1200(r4, r3);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r4 = new com.luck.picture.lib.entity.LocalMediaFolder;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r4.<init>();	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r4.setImageNum(r0);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r0 = 1;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r4.setChecked(r0);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r6 = -1;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r4.setBucketId(r6);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r6 = r2.moveToFirst();	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        if (r6 == 0) goto L_0x0166;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
    L_0x0154:
        r6 = com.luck.picture.lib.tools.SdkVersionUtils.checkedAndroid_Q();	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        if (r6 == 0) goto L_0x015f;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
    L_0x015a:
        r6 = com.luck.picture.lib.model.LocalMediaPageLoader.access$1300(r2);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        goto L_0x0163;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
    L_0x015f:
        r6 = com.luck.picture.lib.model.LocalMediaPageLoader.access$1400(r2);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
    L_0x0163:
        r4.setFirstImagePath(r6);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
    L_0x0166:
        r6 = r1.this$0;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r6 = com.luck.picture.lib.model.LocalMediaPageLoader.access$600(r6);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r6 = r6.chooseMode;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r7 = com.luck.picture.lib.config.PictureMimeType.ofAudio();	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        if (r6 != r7) goto L_0x0181;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
    L_0x0174:
        r6 = r1.this$0;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r6 = com.luck.picture.lib.model.LocalMediaPageLoader.access$400(r6);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r7 = com.luck.picture.lib.R.string.picture_all_audio;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r6 = r6.getString(r7);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        goto L_0x018d;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
    L_0x0181:
        r6 = r1.this$0;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r6 = com.luck.picture.lib.model.LocalMediaPageLoader.access$400(r6);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r7 = com.luck.picture.lib.R.string.picture_camera_roll;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r6 = r6.getString(r7);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
    L_0x018d:
        r4.setName(r6);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r6 = r1.this$0;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r6 = com.luck.picture.lib.model.LocalMediaPageLoader.access$600(r6);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r6 = r6.chooseMode;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r4.setOfAllType(r6);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r4.setCameraFolder(r0);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r3.add(r5, r4);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        if (r2 == 0) goto L_0x01ac;
    L_0x01a3:
        r0 = r2.isClosed();
        if (r0 != 0) goto L_0x01ac;
    L_0x01a9:
        r2.close();
    L_0x01ac:
        return r3;
    L_0x01ad:
        r0 = move-exception;
        goto L_0x01dc;
    L_0x01af:
        r0 = move-exception;
        r0.printStackTrace();	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r3 = com.luck.picture.lib.model.LocalMediaPageLoader.access$700();	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r4 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r4.<init>();	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r5 = "loadAllMedia Data Error: ";	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r4.append(r5);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r0 = r0.getMessage();	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r4.append(r0);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r0 = r4.toString();	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        android.util.Log.i(r3, r0);	 Catch:{ Exception -> 0x01af, all -> 0x01ad }
        r0 = 0;
        if (r2 == 0) goto L_0x01db;
    L_0x01d2:
        r3 = r2.isClosed();
        if (r3 != 0) goto L_0x01db;
    L_0x01d8:
        r2.close();
    L_0x01db:
        return r0;
    L_0x01dc:
        if (r2 == 0) goto L_0x01e7;
    L_0x01de:
        r3 = r2.isClosed();
        if (r3 != 0) goto L_0x01e7;
    L_0x01e4:
        r2.close();
    L_0x01e7:
        throw r0;
    L_0x01e8:
        if (r2 == 0) goto L_0x01f3;
    L_0x01ea:
        r0 = r2.isClosed();
        if (r0 != 0) goto L_0x01f3;
    L_0x01f0:
        r2.close();
    L_0x01f3:
        r0 = new java.util.ArrayList;
        r0.<init>();
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.model.LocalMediaPageLoader$2.doInBackground():java.util.List<com.luck.picture.lib.entity.LocalMediaFolder>");
    }

    LocalMediaPageLoader$2(LocalMediaPageLoader localMediaPageLoader, OnQueryDataResultListener onQueryDataResultListener) {
        this.this$0 = localMediaPageLoader;
        this.val$listener = onQueryDataResultListener;
    }

    public void onSuccess(List<LocalMediaFolder> list) {
        OnQueryDataResultListener onQueryDataResultListener = this.val$listener;
        if (onQueryDataResultListener != null && list != null) {
            onQueryDataResultListener.onComplete(list, 1, false);
        }
    }
}
