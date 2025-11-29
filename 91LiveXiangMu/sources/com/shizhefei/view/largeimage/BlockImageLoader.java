package com.shizhefei.view.largeimage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import android.os.Build;
import android.support.v4.util.Pools;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SparseIntArray;
import com.shizhefei.view.largeimage.TaskQueue;
import com.shizhefei.view.largeimage.factory.BitmapDecoderFactory;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class BlockImageLoader {
    private static int BASE_BLOCKSIZE;
    public static boolean DEBUG;
    private static Pools.SynchronizedPool<Bitmap> bitmapPool = new Pools.SynchronizedPool<>(6);
    private Context context;
    private LoadData mLoadData;
    private OnImageLoadListener onImageLoadListener;
    private OnLoadStateChangeListener onLoadStateChangeListener;
    private Pools.SimplePool<BlockData> blockDataPool = new Pools.SimplePool<>(64);
    private Pools.SimplePool<DrawData> drawDataPool = new Pools.SimplePool<>(64);
    private SparseIntArray sparseIntArray = new SparseIntArray();
    private TaskQueue taskQueue = new TaskQueue();

    /* loaded from: classes3.dex */
    public interface OnImageLoadListener {
        void onBlockImageLoadFinished();

        void onLoadFail(Exception exc);

        void onLoadImageSize(int i, int i2);
    }

    /* loaded from: classes3.dex */
    public interface OnLoadStateChangeListener {
        void onLoadFinished(int i, Object obj, boolean z, Throwable th);

        void onLoadStart(int i, Object obj);
    }

    private int getNearScale(int i) {
        int i2 = 1;
        while (i2 < i) {
            i2 *= 2;
        }
        return i2;
    }

    private boolean isUnRunning(TaskQueue.Task task) {
        return task == null;
    }

    public BlockImageLoader(Context context) {
        this.context = context;
        if (BASE_BLOCKSIZE <= 0) {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            int i = displayMetrics.heightPixels;
            int i2 = displayMetrics.widthPixels;
            BASE_BLOCKSIZE = ((i + i2) / 4) + ((i + i2) % 4 == 0 ? 2 : 1);
        }
    }

    public boolean hasLoad() {
        LoadData loadData = this.mLoadData;
        return (loadData == null || loadData.mDecoder == null) ? false : true;
    }

    public void setOnImageLoadListener(OnImageLoadListener onImageLoadListener) {
        this.onImageLoadListener = onImageLoadListener;
    }

    public void setOnLoadStateChangeListener(OnLoadStateChangeListener onLoadStateChangeListener) {
        this.onLoadStateChangeListener = onLoadStateChangeListener;
    }

    public void setBitmapDecoderFactory(BitmapDecoderFactory bitmapDecoderFactory) {
        LoadData loadData = this.mLoadData;
        if (loadData != null) {
            release(loadData);
        }
        this.mLoadData = new LoadData(bitmapDecoderFactory);
    }

    private void release(LoadData loadData) {
        if (DEBUG) {
            Log.d("Loader", "release loadData:" + loadData);
        }
        cancelTask(loadData.task);
        loadData.task = null;
        recycleMap(loadData.smallDataMap);
        recycleMap(loadData.currentScaleDataMap);
    }

    public void stopLoad() {
        if (this.mLoadData != null) {
            if (DEBUG) {
                Log.d("Loader", "stopLoad ");
            }
            cancelTask(this.mLoadData.task);
            this.mLoadData.task = null;
            Map<Position, BlockData> map = this.mLoadData.currentScaleDataMap;
            if (map != null) {
                for (BlockData blockData : map.values()) {
                    cancelTask(blockData.task);
                    blockData.task = null;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x027f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0282 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x026d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void loadImageBlocks(List<DrawData> list, float f, Rect rect, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        String str;
        int i7;
        int i8;
        int i9;
        String str2;
        BlockImageLoader blockImageLoader;
        int i10;
        int i11;
        int i12;
        int i13;
        LoadData loadData = this.mLoadData;
        int nearScale = getNearScale(f);
        int i14 = loadData.currentScale;
        for (DrawData drawData : list) {
            drawData.bitmap = null;
            this.drawDataPool.release(drawData);
        }
        list.clear();
        if (loadData.mDecoder != null) {
            int i15 = loadData.imageWidth;
            int i16 = loadData.imageHeight;
            BitmapRegionDecoder bitmapRegionDecoder = loadData.mDecoder;
            if (loadData.thumbnailBlockData == null) {
                int ceil = (int) Math.ceil(Math.sqrt(((i15 * i16) * 1.0d) / ((this.context.getResources().getDisplayMetrics().widthPixels / 2) * (this.context.getResources().getDisplayMetrics().heightPixels / 2))));
                int nearScale2 = getNearScale(ceil);
                if (nearScale2 < ceil) {
                    nearScale2 *= 2;
                }
                loadData.thumbnailScale = nearScale2;
                loadData.thumbnailBlockData = new BlockData();
            }
            int i17 = loadData.thumbnailScale;
            if (loadData.thumbnailBlockData.bitmap != null) {
                i3 = i14;
                i4 = nearScale;
                DrawData acquire = this.drawDataPool.acquire();
                if (acquire == null) {
                    acquire = new DrawData();
                }
                acquire.imageRect.set(rect);
                int dip2px = (int) (dip2px(this.context, 100.0f) * f);
                Rect rect2 = acquire.imageRect;
                rect2.right += dip2px;
                rect2.top -= dip2px;
                rect2.left -= dip2px;
                rect2.bottom += dip2px;
                if (rect2.left < 0) {
                    rect2.left = 0;
                }
                Rect rect3 = acquire.imageRect;
                if (rect3.top < 0) {
                    rect3.top = 0;
                }
                Rect rect4 = acquire.imageRect;
                if (rect4.right > i15) {
                    rect4.right = i15;
                }
                Rect rect5 = acquire.imageRect;
                if (rect5.bottom > i16) {
                    rect5.bottom = i16;
                }
                float f2 = i17;
                acquire.srcRect.left = (int) Math.abs((acquire.imageRect.left * 1.0f) / f2);
                acquire.srcRect.right = (int) Math.abs((acquire.imageRect.right * 1.0f) / f2);
                acquire.srcRect.top = (int) Math.abs((acquire.imageRect.top * 1.0f) / f2);
                acquire.srcRect.bottom = (int) Math.abs((acquire.imageRect.bottom * 1.0f) / f2);
                acquire.bitmap = loadData.thumbnailBlockData.bitmap;
                list.add(acquire);
            } else if (isUnRunning(loadData.thumbnailBlockData.task)) {
                i3 = i14;
                i4 = nearScale;
                loadData.thumbnailBlockData.task = new LoadThumbnailTask(loadData, bitmapRegionDecoder, i17, i15, i16, this.onImageLoadListener, this.onLoadStateChangeListener);
                exeTask(loadData.thumbnailBlockData.task);
            } else {
                i3 = i14;
                i4 = nearScale;
            }
            if (DEBUG) {
                StringBuilder sb = new StringBuilder();
                sb.append("loadImageBlocks ---------- imageRect:");
                sb.append(rect);
                sb.append(" imageScale:");
                sb.append(f);
                sb.append(" currentScale:");
                i5 = i4;
                sb.append(i5);
                Log.d("Loader", sb.toString());
            } else {
                i5 = i4;
            }
            if (i17 > i5) {
                int i18 = BASE_BLOCKSIZE;
                int i19 = i18 * i5;
                int i20 = i18 * i5;
                int i21 = (i16 / i20) + (i16 % i20 == 0 ? 0 : 1);
                int i22 = (i15 / i20) + (i15 % i20 == 0 ? 0 : 1);
                int i23 = rect.top / i20;
                int i24 = rect.bottom;
                int i25 = (i24 / i20) + (i24 % i20 == 0 ? 0 : 1);
                int i26 = i17;
                int i27 = rect.left / i20;
                int i28 = rect.right;
                int i29 = (i28 / i20) + (i28 % i20 == 0 ? 0 : 1);
                if (i23 < 0) {
                    i23 = 0;
                }
                if (i27 < 0) {
                    i27 = 0;
                }
                if (i25 > i21) {
                    i25 = i21;
                }
                int i30 = i15;
                if (i29 > i22) {
                    i29 = i22;
                }
                int i31 = i29 - i27;
                int i32 = i25 - i23;
                if (i31 * i32 <= 16) {
                    int i33 = i20 - (rect.top % i20);
                    int i34 = rect.bottom % i20;
                    str = "Loader";
                    if (i31 == 1) {
                        i10 = 0;
                    } else if (i31 == 2) {
                        i10 = i20 / 2;
                    } else {
                        i10 = i31 == 3 ? (i20 / 8) * 7 : Integer.MAX_VALUE;
                    }
                    if (i33 > i34) {
                        if (i33 > i10) {
                            i12 = i23 + 1;
                            i11 = i25;
                            int i35 = i20 - (rect.left % i20);
                            int i36 = rect.right % i20;
                            i6 = i23;
                            if (i32 == 1) {
                                i13 = 0;
                            } else if (i32 == 2) {
                                i13 = i20 / 2;
                            } else {
                                i13 = i32 == 3 ? (i20 / 8) * 7 : Integer.MAX_VALUE;
                            }
                            i7 = (i35 <= i36 ? i36 <= i13 : i35 <= i13) ? i27 : i27 + 1;
                            i8 = i12 < 0 ? 0 : i12;
                            if (i7 < 0) {
                                i7 = 0;
                            }
                            if (i11 <= i21) {
                                i21 = i11;
                            }
                            if (i29 <= i22) {
                                i22 = i29;
                            }
                        }
                    } else if (i34 > i10) {
                        i11 = i25 + 1;
                        i12 = i23;
                        int i352 = i20 - (rect.left % i20);
                        int i362 = rect.right % i20;
                        i6 = i23;
                        if (i32 == 1) {
                        }
                        if (i352 <= i362) {
                        }
                        if (i12 < 0) {
                        }
                        if (i7 < 0) {
                        }
                        if (i11 <= i21) {
                        }
                        if (i29 <= i22) {
                        }
                    }
                    i12 = i23;
                    i11 = i25;
                    int i3522 = i20 - (rect.left % i20);
                    int i3622 = rect.right % i20;
                    i6 = i23;
                    if (i32 == 1) {
                    }
                    if (i3522 <= i3622) {
                    }
                    if (i12 < 0) {
                    }
                    if (i7 < 0) {
                    }
                    if (i11 <= i21) {
                    }
                    if (i29 <= i22) {
                    }
                } else {
                    i6 = i23;
                    str = "Loader";
                    i7 = i27;
                    i22 = i29;
                    i21 = i25;
                    i8 = i6;
                }
                LinkedList linkedList = new LinkedList();
                Map<Position, BlockData> map = loadData.currentScaleDataMap;
                if (map == null || i3 == i5) {
                    blockImageLoader = this;
                    i9 = i27;
                    str2 = str;
                } else {
                    Map<Position, BlockData> map2 = loadData.smallDataMap;
                    if (DEBUG) {
                        StringBuilder sb2 = new StringBuilder();
                        i9 = i27;
                        sb2.append("preScale:");
                        sb2.append(i3);
                        sb2.append(" currentScale:");
                        sb2.append(i5);
                        sb2.append(" ds:");
                        sb2.append((i5 * 1.0f) / i3);
                        String sb3 = sb2.toString();
                        str2 = str;
                        Log.d(str2, sb3);
                    } else {
                        i9 = i27;
                        str2 = str;
                    }
                    if (i5 == i3 * 2) {
                        loadData.currentScaleDataMap = map2;
                        blockImageLoader = this;
                        blockImageLoader.recycleMap(map);
                        loadData.smallDataMap = map;
                        if (DEBUG) {
                            Log.d(str2, "相当于图片通过手势缩小了2倍，原先相对模糊的small 已经被定义为 当前的缩放度");
                        }
                    } else {
                        blockImageLoader = this;
                        if (i5 == i3 / 2) {
                            loadData.smallDataMap = map;
                            blockImageLoader.recycleMap(map2);
                            loadData.currentScaleDataMap = map2;
                            if (DEBUG) {
                                Log.d(str2, "相当于通过手势放大了2倍，原先相对清晰的large 已经被定义为 当前的缩放度");
                            }
                        } else {
                            blockImageLoader.recycleMap(map2);
                            blockImageLoader.recycleMap(map);
                            if (DEBUG) {
                                Log.d(str2, "相对原先 缩小倍数过多，放大倍数过多，这种情况是直接设置scale，通过手势都会走上面的倍数");
                            }
                        }
                    }
                }
                loadData.currentScale = i5;
                if (loadData.currentScaleDataMap == null) {
                    loadData.currentScaleDataMap = new HashMap();
                }
                Position position = new Position();
                ArrayList arrayList = new ArrayList();
                Map<Position, BlockData> map3 = loadData.currentScaleDataMap;
                loadData.currentScaleDataMap = new HashMap();
                int i37 = i6;
                while (i37 < i25) {
                    int i38 = i9;
                    while (i38 < i29) {
                        position.set(i37, i38);
                        BlockData addRequestBlock = addRequestBlock(position, map3.get(position), loadData.currentScaleDataMap, i5, i30, i16, bitmapRegionDecoder);
                        if (addRequestBlock.bitmap != null) {
                            DrawData acquire2 = this.drawDataPool.acquire();
                            if (acquire2 == null) {
                                acquire2 = new DrawData();
                            }
                            Rect rect6 = acquire2.imageRect;
                            rect6.left = i38 * i19;
                            rect6.top = i37 * i19;
                            rect6.right = rect6.left + (addRequestBlock.realImageRect.width() * i5);
                            rect6.bottom = rect6.top + (addRequestBlock.realImageRect.height() * i5);
                            acquire2.srcRect.set(0, 0, addRequestBlock.realImageRect.width(), addRequestBlock.realImageRect.height());
                            acquire2.bitmap = addRequestBlock.bitmap;
                            arrayList.add(acquire2);
                            if (DEBUG) {
                                Log.d(str2, "cache add--  添加  normal position :" + position + " src:" + acquire2.srcRect + " imageRect:" + acquire2.imageRect + " w:" + acquire2.imageRect.width() + " h:" + acquire2.imageRect.height());
                            }
                            linkedList = linkedList;
                        } else {
                            linkedList = linkedList;
                            linkedList.add(new Position(i37, i38));
                        }
                        i38++;
                        i29 = i29;
                        i37 = i37;
                        blockImageLoader = this;
                        position = position;
                        str2 = str2;
                        arrayList = arrayList;
                        i22 = i22;
                        i21 = i21;
                        i30 = i30;
                        i7 = i7;
                        map3 = map3;
                        i26 = i26;
                        i9 = i9;
                        loadData = loadData;
                        i25 = i25;
                        i5 = i5;
                        i8 = i8;
                    }
                    i37++;
                    linkedList = linkedList;
                    i22 = i22;
                    i21 = i21;
                    i7 = i7;
                    i26 = i26;
                    i9 = i9;
                    loadData = loadData;
                    i25 = i25;
                    i5 = i5;
                    i8 = i8;
                }
                int i39 = i9;
                Map<Position, BlockData> map4 = map3;
                LoadData loadData2 = loadData;
                LinkedList linkedList2 = linkedList;
                int i40 = i22;
                ArrayList arrayList2 = arrayList;
                int i41 = i8;
                while (i41 < i6) {
                    int i42 = i40;
                    int i43 = i7;
                    while (i43 < i42) {
                        position.set(i41, i43);
                        addRequestBlock(position, map4.get(position), loadData2.currentScaleDataMap, i5, i30, i16, bitmapRegionDecoder);
                        i43++;
                        i42 = i42;
                        linkedList2 = linkedList2;
                        loadData2 = loadData2;
                        map4 = map4;
                        arrayList2 = arrayList2;
                        i6 = i6;
                    }
                    i6 = i6;
                    i41++;
                    arrayList2 = arrayList2;
                    i40 = i42;
                }
                int i44 = i21;
                for (int i45 = i25; i45 < i44; i45++) {
                    int i46 = i7;
                    while (i46 < i40) {
                        position.set(i45, i46);
                        addRequestBlock(position, map4.get(position), loadData2.currentScaleDataMap, i5, i30, i16, bitmapRegionDecoder);
                        i46++;
                        i44 = i44;
                    }
                }
                int i47 = i6;
                while (i47 < i25) {
                    int i48 = i7;
                    while (i48 < i39) {
                        position.set(i47, i48);
                        i39 = i39;
                        addRequestBlock(position, map4.get(position), loadData2.currentScaleDataMap, i5, i30, i16, bitmapRegionDecoder);
                        i48++;
                        i47 = i47;
                    }
                    i39 = i39;
                    i47++;
                }
                int i49 = i6;
                while (i49 < i25) {
                    int i50 = i29;
                    while (i50 < i40) {
                        position.set(i49, i50);
                        addRequestBlock(position, map4.get(position), loadData2.currentScaleDataMap, i5, i30, i16, bitmapRegionDecoder);
                        i50++;
                        i49 = i49;
                    }
                    i49++;
                }
                map4.keySet().removeAll(loadData2.currentScaleDataMap.keySet());
                if (DEBUG) {
                    Log.d(str2, "preCurrentDataMap: " + map4.toString() + " needShowPositions：" + linkedList2);
                }
                recycleMap(map4);
                list.addAll(loadSmallDatas(loadData2, i5, linkedList2, i6, i25, i39, i29));
                list.addAll(arrayList2);
                if (DEBUG) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("detail current scale:");
                    sb4.append(i5);
                    sb4.append(" startRow:");
                    sb4.append(i6);
                    sb4.append(" endRow:");
                    sb4.append(i25);
                    sb4.append(" startCol:");
                    sb4.append(i39);
                    sb4.append(" endCol:");
                    sb4.append(i29);
                    sb4.append(" blockSize:");
                    sb4.append(i19);
                    sb4.append(" size:");
                    sb4.append(loadData2.currentScaleDataMap.size());
                    sb4.append(" small size:");
                    Map<Position, BlockData> map5 = loadData2.smallDataMap;
                    sb4.append(map5 == null ? "null" : Integer.valueOf(map5.size()));
                    Log.d(str2, sb4.toString());
                    Log.d(str2, "detail thumbnailScale:" + i26 + " cacheStartRow:" + i8 + " cacheEndRow:" + i44 + " cacheStartCol:" + i7 + " cacheEndCol:" + i40 + " draDataList.size:" + list.size());
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("detail imageRect:");
                    sb5.append(rect);
                    Log.d(str2, sb5.toString());
                    this.sparseIntArray.put(loadData2.currentScaleDataMap.size(), this.sparseIntArray.get(loadData2.currentScaleDataMap.size(), 0) + 1);
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append("detail 统计次数 ");
                    for (int i51 = 0; i51 < this.sparseIntArray.size(); i51++) {
                        sb6.append("size:" + this.sparseIntArray.keyAt(i51) + "->time:" + this.sparseIntArray.valueAt(i51) + ConstantUtils.PLACEHOLDER_STR_TWO);
                    }
                    Log.d(str2, sb6.toString());
                }
            }
        } else if (isUnRunning(loadData.task)) {
            loadData.task = new LoadImageInfoTask(loadData, this.onImageLoadListener, this.onLoadStateChangeListener);
            exeTask(loadData.task);
        }
    }

    private List<DrawData> loadSmallDatas(LoadData loadData, int i, List<Position> list, int i2, int i3, int i4, int i5) {
        Iterator<Map.Entry<Position, BlockData>> it2;
        int i6;
        int i7;
        LoadData loadData2 = loadData;
        ArrayList arrayList = new ArrayList();
        String str = "Loader";
        if (DEBUG) {
            StringBuilder sb = new StringBuilder();
            sb.append("之前 loadData.largeDataMap :");
            Map<Position, BlockData> map = loadData2.smallDataMap;
            sb.append(map == null ? "null" : Integer.valueOf(map.size()));
            Log.d(str, sb.toString());
        }
        Position position = new Position();
        Map<Position, BlockData> map2 = loadData2.smallDataMap;
        if (map2 != null && !map2.isEmpty()) {
            int i8 = i * 2;
            int i9 = i8 / i;
            int i10 = BASE_BLOCKSIZE * i;
            int i11 = i2 / 2;
            int i12 = i3 / 2;
            int i13 = i4 / 2;
            int i14 = i5 / 2;
            Iterator<Map.Entry<Position, BlockData>> it3 = loadData2.smallDataMap.entrySet().iterator();
            while (it3.hasNext()) {
                Map.Entry<Position, BlockData> next = it3.next();
                Position key = next.getKey();
                BlockData value = next.getValue();
                if (DEBUG) {
                    StringBuilder sb2 = new StringBuilder();
                    it2 = it3;
                    sb2.append("cache add-- 遍历 largeDataMap position :");
                    sb2.append(key);
                    Log.d(str, sb2.toString());
                } else {
                    it2 = it3;
                }
                cancelTask(value.task);
                loadData2.task = null;
                if (list.isEmpty()) {
                    it3 = it2;
                } else {
                    if (value.bitmap == null || (i6 = key.row) < i11 || i6 > i12 || (i7 = key.col) < i13 || i7 > i14) {
                        i9 = i9;
                        i11 = i11;
                        i12 = i12;
                        i13 = i13;
                        i14 = i14;
                        str = str;
                        it2.remove();
                        recycleBlock(value);
                    } else {
                        int i15 = i6 * i9;
                        int i16 = i15 + i9;
                        int i17 = i7 * i9;
                        i11 = i11;
                        int i18 = i17 + i9;
                        i12 = i12;
                        int width = value.realImageRect.width();
                        i13 = i13;
                        int height = value.realImageRect.height();
                        i14 = i14;
                        int ceil = (int) Math.ceil((BASE_BLOCKSIZE * 1.0f) / i9);
                        int i19 = i15;
                        int i20 = 0;
                        while (i19 < i16) {
                            int i21 = i20 * ceil;
                            if (i21 >= height) {
                                break;
                            }
                            int i22 = i17;
                            int i23 = 0;
                            while (true) {
                                if (i22 >= i18) {
                                    width = width;
                                    height = height;
                                    ceil = ceil;
                                    i17 = i17;
                                    str = str;
                                    break;
                                }
                                int i24 = i23 * ceil;
                                if (i24 >= width) {
                                    str = str;
                                    width = width;
                                    height = height;
                                    ceil = ceil;
                                    i17 = i17;
                                    break;
                                }
                                position.set(i19, i22);
                                if (list.remove(position)) {
                                    int i25 = i24 + ceil;
                                    int i26 = i21 + ceil;
                                    if (i25 > width) {
                                        i25 = width;
                                    }
                                    width = width;
                                    if (i26 > height) {
                                        i26 = height;
                                    }
                                    DrawData acquire = this.drawDataPool.acquire();
                                    if (acquire == null) {
                                        acquire = new DrawData();
                                    }
                                    height = height;
                                    acquire.bitmap = value.bitmap;
                                    Rect rect = acquire.imageRect;
                                    ceil = ceil;
                                    rect.left = i22 * i10;
                                    rect.top = i19 * i10;
                                    rect.right = rect.left + ((i25 - i24) * i8);
                                    rect.bottom = rect.top + ((i26 - i21) * i8);
                                    acquire.srcRect.set(i24, i21, i25, i26);
                                    acquire.bitmap = value.bitmap;
                                    arrayList.add(acquire);
                                    if (DEBUG) {
                                        str = str;
                                        Log.d(str, "cache add--添加  smallDataMap position :" + key + " 到 当前currentScalePosition:" + position + " src:" + acquire.srcRect + "w:" + acquire.srcRect.width() + " h:" + acquire.srcRect.height() + " imageRect:" + acquire.imageRect + " w:" + acquire.imageRect.width() + " h:" + acquire.imageRect.height());
                                    } else {
                                        str = str;
                                    }
                                } else {
                                    str = str;
                                    width = width;
                                    height = height;
                                    ceil = ceil;
                                }
                                i22++;
                                i23++;
                                i18 = i18;
                                i17 = i17;
                            }
                            i19++;
                            i20++;
                            i16 = i16;
                            i9 = i9;
                            i18 = i18;
                        }
                        str = str;
                        i9 = i9;
                    }
                    loadData2 = loadData;
                    it3 = it2;
                }
            }
        }
        return arrayList;
    }

    private void exeTask(TaskQueue.Task task) {
        this.taskQueue.addTask(task);
    }

    private void cancelTask(TaskQueue.Task task) {
        if (task != null) {
            this.taskQueue.cancelTask(task);
        }
    }

    private void recycleMap(Map<Position, BlockData> map) {
        if (map != null) {
            for (Map.Entry<Position, BlockData> entry : map.entrySet()) {
                recycleBlock(entry.getValue());
            }
            map.clear();
        }
    }

    private void recycleBlock(BlockData blockData) {
        cancelTask(blockData.task);
        blockData.task = null;
        Bitmap bitmap = blockData.bitmap;
        if (bitmap != null) {
            bitmapPool.release(bitmap);
            blockData.bitmap = null;
        }
        this.blockDataPool.release(blockData);
    }

    private BlockData addRequestBlock(Position position, BlockData blockData, Map<Position, BlockData> map, int i, int i2, int i3, BitmapRegionDecoder bitmapRegionDecoder) {
        BlockData blockData2;
        if (blockData == null) {
            blockData2 = this.blockDataPool.acquire();
            if (blockData2 == null) {
                blockData2 = new BlockData(new Position(position.row, position.col));
            } else {
                Position position2 = blockData2.position;
                if (position2 == null) {
                    blockData2.position = new Position(position.row, position.col);
                } else {
                    position2.set(position.row, position.col);
                }
            }
        } else {
            blockData2 = blockData;
        }
        if (blockData2.bitmap == null && isUnRunning(blockData2.task)) {
            blockData2.task = new LoadBlockTask(blockData2.position, blockData2, i, i2, i3, bitmapRegionDecoder, this.onImageLoadListener, this.onLoadStateChangeListener);
            exeTask(blockData2.task);
        }
        map.put(blockData2.position, blockData2);
        return blockData2;
    }

    private int getNearScale(float f) {
        return getNearScale(Math.round(f));
    }

    static int dip2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getWidth() {
        LoadData loadData = this.mLoadData;
        if (loadData == null) {
            return 0;
        }
        return loadData.imageWidth;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getHeight() {
        LoadData loadData = this.mLoadData;
        if (loadData == null) {
            return 0;
        }
        return loadData.imageHeight;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class LoadData {
        int currentScale;
        Map<Position, BlockData> currentScaleDataMap;
        private int imageHeight;
        private int imageWidth;
        private BitmapRegionDecoder mDecoder;
        private BitmapDecoderFactory mFactory;
        Map<Position, BlockData> smallDataMap;
        private LoadImageInfoTask task;
        private volatile BlockData thumbnailBlockData;
        private volatile int thumbnailScale;

        LoadData(BitmapDecoderFactory bitmapDecoderFactory) {
            this.mFactory = bitmapDecoderFactory;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class BlockData {
        Bitmap bitmap;
        Position position;
        Rect realImageRect = new Rect();
        TaskQueue.Task task;

        BlockData() {
        }

        BlockData(Position position) {
            this.position = position;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class DrawData {
        Bitmap bitmap;
        Rect srcRect = new Rect();
        Rect imageRect = new Rect();

        DrawData() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class Position {
        int col;
        int row;

        Position() {
        }

        Position(int i, int i2) {
            this.row = i;
            this.col = i2;
        }

        Position set(int i, int i2) {
            this.row = i;
            this.col = i2;
            return this;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Position)) {
                return false;
            }
            Position position = (Position) obj;
            return this.row == position.row && this.col == position.col;
        }

        public int hashCode() {
            return ((629 + this.row) * 37) + this.col;
        }

        public String toString() {
            return "row:" + this.row + " col:" + this.col;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class LoadImageInfoTask extends TaskQueue.Task {
        private volatile BitmapRegionDecoder decoder;
        private volatile Exception e;
        private volatile int imageHeight;
        private LoadData imageInfo;
        private volatile int imageWidth;
        private BitmapDecoderFactory mFactory;
        private OnImageLoadListener onImageLoadListener;
        private OnLoadStateChangeListener onLoadStateChangeListener;

        LoadImageInfoTask(LoadData loadData, OnImageLoadListener onImageLoadListener, OnLoadStateChangeListener onLoadStateChangeListener) {
            this.imageInfo = loadData;
            this.mFactory = this.imageInfo.mFactory;
            this.onImageLoadListener = onImageLoadListener;
            this.onLoadStateChangeListener = onLoadStateChangeListener;
            if (BlockImageLoader.DEBUG) {
                Log.d("Loader", "start LoadImageInfoTask:imageW:" + this.imageWidth + " imageH:" + this.imageHeight);
            }
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            super.onPreExecute();
            OnLoadStateChangeListener onLoadStateChangeListener = this.onLoadStateChangeListener;
            if (onLoadStateChangeListener != null) {
                onLoadStateChangeListener.onLoadStart(0, null);
            }
        }

        @Override // com.shizhefei.view.largeimage.TaskQueue.Task
        protected void doInBackground() {
            try {
                this.decoder = this.mFactory.made();
                this.imageWidth = this.decoder.getWidth();
                this.imageHeight = this.decoder.getHeight();
                if (BlockImageLoader.DEBUG) {
                    Log.d("Loader", "LoadImageInfoTask doInBackground");
                }
            } catch (Exception e) {
                e.printStackTrace();
                this.e = e;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.shizhefei.view.largeimage.TaskQueue.Task, android.os.AsyncTask
        public void onCancelled() {
            super.onCancelled();
            this.onLoadStateChangeListener = null;
            this.onImageLoadListener = null;
            this.mFactory = null;
            this.imageInfo = null;
            if (BlockImageLoader.DEBUG) {
                Log.d("Loader", "LoadImageInfoTask: onCancelled");
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.shizhefei.view.largeimage.TaskQueue.Task
        public void onPostExecute() {
            super.onPostExecute();
            if (BlockImageLoader.DEBUG) {
                Log.d("Loader", "onPostExecute LoadImageInfoTask:" + this.e + " imageW:" + this.imageWidth + " imageH:" + this.imageHeight + " e:" + this.e);
            }
            this.imageInfo.task = null;
            if (this.e == null) {
                this.imageInfo.imageWidth = this.imageWidth;
                this.imageInfo.imageHeight = this.imageHeight;
                this.imageInfo.mDecoder = this.decoder;
                this.onImageLoadListener.onLoadImageSize(this.imageWidth, this.imageHeight);
            } else {
                this.onImageLoadListener.onLoadFail(this.e);
            }
            OnLoadStateChangeListener onLoadStateChangeListener = this.onLoadStateChangeListener;
            if (onLoadStateChangeListener != null) {
                onLoadStateChangeListener.onLoadFinished(0, null, this.e == null, this.e);
            }
            this.onLoadStateChangeListener = null;
            this.onImageLoadListener = null;
            this.mFactory = null;
            this.imageInfo = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class LoadBlockTask extends TaskQueue.Task {
        private volatile Bitmap bitmap;
        private BlockData blockData;
        private volatile Rect clipImageRect;
        private BitmapRegionDecoder decoder;
        private int imageHeight;
        private int imageWidth;
        private OnImageLoadListener onImageLoadListener;
        private OnLoadStateChangeListener onLoadStateChangeListener;
        private Position position;
        private int scale;
        private volatile Throwable throwable;

        LoadBlockTask(Position position, BlockData blockData, int i, int i2, int i3, BitmapRegionDecoder bitmapRegionDecoder, OnImageLoadListener onImageLoadListener, OnLoadStateChangeListener onLoadStateChangeListener) {
            this.blockData = blockData;
            this.scale = i;
            this.position = position;
            this.imageWidth = i2;
            this.imageHeight = i3;
            this.decoder = bitmapRegionDecoder;
            this.onImageLoadListener = onImageLoadListener;
            this.onLoadStateChangeListener = onLoadStateChangeListener;
            if (BlockImageLoader.DEBUG) {
                Log.d("Loader", "start LoadBlockTask position:" + position + " currentScale:" + i);
            }
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            super.onPreExecute();
            OnLoadStateChangeListener onLoadStateChangeListener = this.onLoadStateChangeListener;
            if (onLoadStateChangeListener != null) {
                onLoadStateChangeListener.onLoadStart(2, this.position);
            }
        }

        @Override // com.shizhefei.view.largeimage.TaskQueue.Task
        protected void doInBackground() {
            if (BlockImageLoader.DEBUG) {
                Log.d("Loader", "doInBackground：" + Thread.currentThread() + ConstantUtils.PLACEHOLDER_STR_ONE + Thread.currentThread().getId());
            }
            int i = BlockImageLoader.BASE_BLOCKSIZE * this.scale;
            Position position = this.position;
            int i2 = position.col * i;
            int i3 = i2 + i;
            int i4 = position.row * i;
            int i5 = i + i4;
            int i6 = this.imageWidth;
            if (i3 > i6) {
                i3 = i6;
            }
            int i7 = this.imageHeight;
            if (i5 > i7) {
                i5 = i7;
            }
            this.clipImageRect = new Rect(i2, i4, i3, i5);
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (Build.VERSION.SDK_INT >= 11) {
                    options.inBitmap = BlockImageLoader.acquireBitmap();
                    options.inMutable = true;
                }
                options.inSampleSize = this.scale;
                this.bitmap = this.decoder.decodeRegion(this.clipImageRect, options);
            } catch (Exception e) {
                if (BlockImageLoader.DEBUG) {
                    Log.d("Loader", this.position.toString() + ConstantUtils.PLACEHOLDER_STR_ONE + this.clipImageRect.toShortString());
                }
                this.throwable = e;
                e.printStackTrace();
            } catch (OutOfMemoryError e2) {
                e2.printStackTrace();
                this.throwable = e2;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.shizhefei.view.largeimage.TaskQueue.Task, android.os.AsyncTask
        public void onCancelled() {
            super.onCancelled();
            if (this.bitmap != null) {
                BlockImageLoader.bitmapPool.release(this.bitmap);
                this.bitmap = null;
            }
            this.decoder = null;
            this.blockData = null;
            this.onImageLoadListener = null;
            this.onLoadStateChangeListener = null;
            this.position = null;
            if (BlockImageLoader.DEBUG) {
                Log.d("Loader", "onCancelled LoadBlockTask position:" + this.position + " currentScale:" + this.scale + " bit:");
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.shizhefei.view.largeimage.TaskQueue.Task
        public void onPostExecute() {
            String str;
            super.onPostExecute();
            if (BlockImageLoader.DEBUG) {
                StringBuilder sb = new StringBuilder();
                sb.append("finish LoadBlockTask position:");
                sb.append(this.position);
                sb.append(" currentScale:");
                sb.append(this.scale);
                sb.append(" bitmap: ");
                if (this.bitmap == null) {
                    str = "";
                } else {
                    str = this.bitmap.getWidth() + " bitH:" + this.bitmap.getHeight();
                }
                sb.append(str);
                Log.d("Loader", sb.toString());
            }
            this.blockData.task = null;
            boolean z = false;
            if (this.bitmap != null) {
                this.blockData.bitmap = this.bitmap;
                this.blockData.realImageRect.set(0, 0, this.clipImageRect.width() / this.scale, this.clipImageRect.height() / this.scale);
                OnImageLoadListener onImageLoadListener = this.onImageLoadListener;
                if (onImageLoadListener != null) {
                    onImageLoadListener.onBlockImageLoadFinished();
                }
            }
            OnLoadStateChangeListener onLoadStateChangeListener = this.onLoadStateChangeListener;
            if (onLoadStateChangeListener != null) {
                Position position = this.position;
                if (this.throwable == null) {
                    z = true;
                }
                onLoadStateChangeListener.onLoadFinished(2, position, z, this.throwable);
            }
            this.decoder = null;
            this.blockData = null;
            this.onImageLoadListener = null;
            this.onLoadStateChangeListener = null;
            this.position = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap acquireBitmap() {
        Bitmap acquire = bitmapPool.acquire();
        if (acquire != null) {
            return acquire;
        }
        int i = BASE_BLOCKSIZE;
        return Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
    }

    /* loaded from: classes3.dex */
    private static class LoadThumbnailTask extends TaskQueue.Task {
        private volatile Bitmap bitmap;
        private BitmapRegionDecoder decoder;
        private int imageHeight;
        private int imageWidth;
        private LoadData loadData;
        private OnImageLoadListener onImageLoadListener;
        private OnLoadStateChangeListener onLoadStateChangeListener;
        private int scale;
        private volatile Throwable throwable;

        LoadThumbnailTask(LoadData loadData, BitmapRegionDecoder bitmapRegionDecoder, int i, int i2, int i3, OnImageLoadListener onImageLoadListener, OnLoadStateChangeListener onLoadStateChangeListener) {
            this.loadData = loadData;
            this.scale = i;
            this.imageWidth = i2;
            this.imageHeight = i3;
            this.decoder = bitmapRegionDecoder;
            this.onImageLoadListener = onImageLoadListener;
            this.onLoadStateChangeListener = onLoadStateChangeListener;
            if (BlockImageLoader.DEBUG) {
                Log.d("Loader", "LoadThumbnailTask LoadThumbnailTask thumbnailScale:" + i);
            }
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            super.onPreExecute();
            OnLoadStateChangeListener onLoadStateChangeListener = this.onLoadStateChangeListener;
            if (onLoadStateChangeListener != null) {
                onLoadStateChangeListener.onLoadStart(1, null);
            }
        }

        @Override // com.shizhefei.view.largeimage.TaskQueue.Task
        protected void doInBackground() {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = this.scale;
            try {
                this.bitmap = this.decoder.decodeRegion(new Rect(0, 0, this.imageWidth, this.imageHeight), options);
            } catch (Exception e) {
                e.printStackTrace();
                this.throwable = e;
            } catch (OutOfMemoryError e2) {
                e2.printStackTrace();
                this.throwable = e2;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.shizhefei.view.largeimage.TaskQueue.Task, android.os.AsyncTask
        public void onCancelled() {
            super.onCancelled();
            this.onImageLoadListener = null;
            this.onLoadStateChangeListener = null;
            this.loadData = null;
            this.decoder = null;
            if (BlockImageLoader.DEBUG) {
                Log.d("Loader", "onCancelled LoadThumbnailTask thumbnailScale:" + this.scale);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.shizhefei.view.largeimage.TaskQueue.Task
        public void onPostExecute() {
            String str;
            super.onPostExecute();
            if (BlockImageLoader.DEBUG) {
                StringBuilder sb = new StringBuilder();
                sb.append("LoadThumbnailTask bitmap:");
                sb.append(this.bitmap);
                sb.append(" currentScale:");
                sb.append(this.scale);
                sb.append(" bitW:");
                if (this.bitmap == null) {
                    str = "";
                } else {
                    str = this.bitmap.getWidth() + " bitH:" + this.bitmap.getHeight();
                }
                sb.append(str);
                Log.d("Loader", sb.toString());
            }
            this.loadData.thumbnailBlockData.task = null;
            if (this.bitmap != null) {
                if (this.loadData.thumbnailBlockData == null) {
                    this.loadData.thumbnailBlockData = new BlockData();
                }
                this.loadData.thumbnailBlockData.bitmap = this.bitmap;
                OnImageLoadListener onImageLoadListener = this.onImageLoadListener;
                if (onImageLoadListener != null) {
                    onImageLoadListener.onBlockImageLoadFinished();
                }
            }
            OnLoadStateChangeListener onLoadStateChangeListener = this.onLoadStateChangeListener;
            if (onLoadStateChangeListener != null) {
                onLoadStateChangeListener.onLoadFinished(1, null, this.throwable == null, this.throwable);
            }
            this.onImageLoadListener = null;
            this.onLoadStateChangeListener = null;
            this.loadData = null;
            this.decoder = null;
        }
    }
}
