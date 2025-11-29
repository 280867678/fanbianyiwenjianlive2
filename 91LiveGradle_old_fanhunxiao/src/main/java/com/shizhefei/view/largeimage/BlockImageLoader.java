package com.shizhefei.view.largeimage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import android.os.Build;
import android.support.p002v4.util.Pools;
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

public class BlockImageLoader {
    private static int BASE_BLOCKSIZE;
    public static boolean DEBUG;
    private static Pools.SynchronizedPool<Bitmap> bitmapPool = new Pools.SynchronizedPool<>(6);
    private Pools.SimplePool<BlockData> blockDataPool = new Pools.SimplePool<>(64);
    private Context context;
    private Pools.SimplePool<DrawData> drawDataPool = new Pools.SimplePool<>(64);
    private LoadData mLoadData;
    private OnImageLoadListener onImageLoadListener;
    private OnLoadStateChangeListener onLoadStateChangeListener;
    private SparseIntArray sparseIntArray = new SparseIntArray();
    private TaskQueue taskQueue = new TaskQueue();

    public interface OnImageLoadListener {
        void onBlockImageLoadFinished();

        void onLoadFail(Exception exc);

        void onLoadImageSize(int i, int i2);
    }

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

    public BlockImageLoader(Context context2) {
        this.context = context2;
        if (BASE_BLOCKSIZE <= 0) {
            DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
            int i = displayMetrics.heightPixels;
            int i2 = displayMetrics.widthPixels;
            BASE_BLOCKSIZE = ((i + i2) / 4) + ((i + i2) % 4 == 0 ? 2 : 1);
        }
    }

    public boolean hasLoad() {
        LoadData loadData = this.mLoadData;
        return (loadData == null || loadData.mDecoder == null) ? false : true;
    }

    public void setOnImageLoadListener(OnImageLoadListener onImageLoadListener2) {
        this.onImageLoadListener = onImageLoadListener2;
    }

    public void setOnLoadStateChangeListener(OnLoadStateChangeListener onLoadStateChangeListener2) {
        this.onLoadStateChangeListener = onLoadStateChangeListener2;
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

    /* JADX WARNING: Removed duplicated region for block: B:100:0x0282 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x028a  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x028c  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x028f  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x0293  */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x0297  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x026b  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x026d  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x027f A[ADDED_TO_REGION] */
    public void loadImageBlocks(List<DrawData> list, float f, Rect rect, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        String str;
        int i7;
        int i8;
        int i9;
        int i10;
        String str2;
        BlockImageLoader blockImageLoader;
        int i11;
        LinkedList linkedList;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        LoadData loadData = this.mLoadData;
        int nearScale = getNearScale(f);
        int i17 = loadData.currentScale;
        for (DrawData drawData : list) {
            drawData.bitmap = null;
            this.drawDataPool.release(drawData);
        }
        list.clear();
        if (loadData.mDecoder != null) {
            int i18 = loadData.imageWidth;
            int i19 = loadData.imageHeight;
            BitmapRegionDecoder bitmapRegionDecoder = loadData.mDecoder;
            if (loadData.thumbnailBlockData == null) {
                int ceil = (int) Math.ceil(Math.sqrt((((double) (i18 * i19)) * 1.0d) / ((double) ((this.context.getResources().getDisplayMetrics().widthPixels / 2) * (this.context.getResources().getDisplayMetrics().heightPixels / 2)))));
                int nearScale2 = getNearScale(ceil);
                if (nearScale2 < ceil) {
                    nearScale2 *= 2;
                }
                loadData.thumbnailScale = nearScale2;
                loadData.thumbnailBlockData = new BlockData();
            }
            int i20 = loadData.thumbnailScale;
            if (loadData.thumbnailBlockData.bitmap != null) {
                i3 = i17;
                i4 = nearScale;
                DrawData acquire = this.drawDataPool.acquire();
                if (acquire == null) {
                    acquire = new DrawData();
                }
                acquire.imageRect.set(rect);
                int dip2px = (int) (((float) dip2px(this.context, 100.0f)) * f);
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
                if (rect4.right > i18) {
                    rect4.right = i18;
                }
                Rect rect5 = acquire.imageRect;
                if (rect5.bottom > i19) {
                    rect5.bottom = i19;
                }
                float f2 = (float) i20;
                acquire.srcRect.left = (int) Math.abs((((float) acquire.imageRect.left) * 1.0f) / f2);
                acquire.srcRect.right = (int) Math.abs((((float) acquire.imageRect.right) * 1.0f) / f2);
                acquire.srcRect.top = (int) Math.abs((((float) acquire.imageRect.top) * 1.0f) / f2);
                acquire.srcRect.bottom = (int) Math.abs((((float) acquire.imageRect.bottom) * 1.0f) / f2);
                acquire.bitmap = loadData.thumbnailBlockData.bitmap;
                list.add(acquire);
            } else if (isUnRunning(loadData.thumbnailBlockData.task)) {
                i3 = i17;
                i4 = nearScale;
                loadData.thumbnailBlockData.task = new LoadThumbnailTask(loadData, bitmapRegionDecoder, i20, i18, i19, this.onImageLoadListener, this.onLoadStateChangeListener);
                exeTask(loadData.thumbnailBlockData.task);
            } else {
                i3 = i17;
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
            if (i20 > i5) {
                int i21 = BASE_BLOCKSIZE;
                int i22 = i21 * i5;
                int i23 = i21 * i5;
                int i24 = (i19 / i23) + (i19 % i23 == 0 ? 0 : 1);
                int i25 = (i18 / i23) + (i18 % i23 == 0 ? 0 : 1);
                int i26 = rect.top / i23;
                int i27 = rect.bottom;
                int i28 = (i27 / i23) + (i27 % i23 == 0 ? 0 : 1);
                int i29 = i20;
                int i30 = rect.left / i23;
                int i31 = rect.right;
                int i32 = (i31 / i23) + (i31 % i23 == 0 ? 0 : 1);
                if (i26 < 0) {
                    i26 = 0;
                }
                if (i30 < 0) {
                    i30 = 0;
                }
                if (i28 > i24) {
                    i28 = i24;
                }
                int i33 = i18;
                if (i32 > i25) {
                    i32 = i25;
                }
                int i34 = i32 - i30;
                int i35 = i28 - i26;
                if (i34 * i35 <= 16) {
                    int i36 = i23 - (rect.top % i23);
                    int i37 = rect.bottom % i23;
                    str = "Loader";
                    if (i34 == 1) {
                        i12 = 0;
                    } else if (i34 == 2) {
                        i12 = i23 / 2;
                    } else {
                        i12 = i34 == 3 ? (i23 / 8) * 7 : Integer.MAX_VALUE;
                    }
                    if (i36 > i37) {
                        if (i36 > i12) {
                            i14 = i26 + 1;
                            i13 = i28;
                            int i38 = i23 - (rect.left % i23);
                            int i39 = rect.right % i23;
                            i6 = i26;
                            if (i35 == 1) {
                                i15 = 0;
                            } else if (i35 == 2) {
                                i15 = i23 / 2;
                            } else {
                                i15 = i35 == 3 ? (i23 / 8) * 7 : Integer.MAX_VALUE;
                            }
                            i16 = (i38 <= i39 ? i39 <= i15 : i38 <= i15) ? i30 : i30 + 1;
                            int i40 = i14 < 0 ? 0 : i14;
                            if (i16 < 0) {
                                i16 = 0;
                            }
                            if (i13 <= i24) {
                                i24 = i13;
                            }
                            if (i32 <= i25) {
                                i25 = i32;
                            }
                            i8 = i16;
                            i7 = i24;
                            i9 = i40;
                        }
                    } else if (i37 > i12) {
                        i13 = i28 + 1;
                        i14 = i26;
                        int i382 = i23 - (rect.left % i23);
                        int i392 = rect.right % i23;
                        i6 = i26;
                        if (i35 == 1) {
                        }
                        if (i382 <= i392) {
                            if (i14 < 0) {
                            }
                            if (i16 < 0) {
                            }
                            if (i13 <= i24) {
                            }
                            if (i32 <= i25) {
                            }
                            i8 = i16;
                            i7 = i24;
                            i9 = i40;
                        } else {
                            if (i14 < 0) {
                            }
                            if (i16 < 0) {
                            }
                            if (i13 <= i24) {
                            }
                            if (i32 <= i25) {
                            }
                            i8 = i16;
                            i7 = i24;
                            i9 = i40;
                        }
                        if (i14 < 0) {
                        }
                        if (i16 < 0) {
                        }
                        if (i13 <= i24) {
                        }
                        if (i32 <= i25) {
                        }
                        i8 = i16;
                        i7 = i24;
                        i9 = i40;
                    }
                    i14 = i26;
                    i13 = i28;
                    int i3822 = i23 - (rect.left % i23);
                    int i3922 = rect.right % i23;
                    i6 = i26;
                    if (i35 == 1) {
                    }
                    if (i3822 <= i3922) {
                    }
                    if (i14 < 0) {
                    }
                    if (i16 < 0) {
                    }
                    if (i13 <= i24) {
                    }
                    if (i32 <= i25) {
                    }
                    i8 = i16;
                    i7 = i24;
                    i9 = i40;
                } else {
                    i6 = i26;
                    str = "Loader";
                    i8 = i30;
                    i25 = i32;
                    i7 = i28;
                    i9 = i6;
                }
                LinkedList linkedList2 = new LinkedList();
                Map<Position, BlockData> map = loadData.currentScaleDataMap;
                if (map == null || i3 == i5) {
                    blockImageLoader = this;
                    i10 = i30;
                    str2 = str;
                } else {
                    Map<Position, BlockData> map2 = loadData.smallDataMap;
                    if (DEBUG) {
                        StringBuilder sb2 = new StringBuilder();
                        i10 = i30;
                        sb2.append("preScale:");
                        sb2.append(i3);
                        sb2.append(" currentScale:");
                        sb2.append(i5);
                        sb2.append(" ds:");
                        sb2.append((((float) i5) * 1.0f) / ((float) i3));
                        String sb3 = sb2.toString();
                        str2 = str;
                        Log.d(str2, sb3);
                    } else {
                        i10 = i30;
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
                int i41 = i6;
                while (i41 < i28) {
                    int i42 = i10;
                    while (i42 < i32) {
                        position.set(i41, i42);
                        BlockData addRequestBlock = addRequestBlock(position, map3.get(position), loadData.currentScaleDataMap, i5, i33, i19, bitmapRegionDecoder);
                        if (addRequestBlock.bitmap != null) {
                            DrawData acquire2 = this.drawDataPool.acquire();
                            if (acquire2 == null) {
                                acquire2 = new DrawData();
                            }
                            Rect rect6 = acquire2.imageRect;
                            rect6.left = i42 * i22;
                            rect6.top = i41 * i22;
                            rect6.right = rect6.left + (addRequestBlock.realImageRect.width() * i5);
                            rect6.bottom = rect6.top + (addRequestBlock.realImageRect.height() * i5);
                            acquire2.srcRect.set(0, 0, addRequestBlock.realImageRect.width(), addRequestBlock.realImageRect.height());
                            acquire2.bitmap = addRequestBlock.bitmap;
                            arrayList.add(acquire2);
                            if (DEBUG) {
                                Log.d(str2, "cache add--  添加  normal position :" + position + " src:" + acquire2.srcRect + " imageRect:" + acquire2.imageRect + " w:" + acquire2.imageRect.width() + " h:" + acquire2.imageRect.height());
                            }
                            linkedList = linkedList2;
                        } else {
                            linkedList = linkedList2;
                            linkedList.add(new Position(i41, i42));
                        }
                        i42++;
                        i32 = i32;
                        linkedList2 = linkedList;
                        i41 = i41;
                        blockImageLoader = this;
                        position = position;
                        str2 = str2;
                        arrayList = arrayList;
                        i25 = i25;
                        i7 = i7;
                        i33 = i33;
                        i8 = i8;
                        map3 = map3;
                        i29 = i29;
                        i10 = i10;
                        loadData = loadData;
                        i28 = i28;
                        i5 = i5;
                        i9 = i9;
                    }
                    i41++;
                    linkedList2 = linkedList2;
                    i25 = i25;
                    i7 = i7;
                    i8 = i8;
                    i29 = i29;
                    i10 = i10;
                    loadData = loadData;
                    i28 = i28;
                    i5 = i5;
                    i9 = i9;
                }
                int i43 = i10;
                Map<Position, BlockData> map4 = map3;
                LoadData loadData2 = loadData;
                LinkedList linkedList3 = linkedList2;
                int i44 = i25;
                ArrayList arrayList2 = arrayList;
                int i45 = i9;
                while (true) {
                    i11 = i6;
                    if (i45 >= i11) {
                        break;
                    }
                    int i46 = i44;
                    int i47 = i8;
                    while (i47 < i46) {
                        position.set(i45, i47);
                        addRequestBlock(position, map4.get(position), loadData2.currentScaleDataMap, i5, i33, i19, bitmapRegionDecoder);
                        i47++;
                        i46 = i46;
                        linkedList3 = linkedList3;
                        loadData2 = loadData2;
                        map4 = map4;
                        arrayList2 = arrayList2;
                        i11 = i11;
                    }
                    i6 = i11;
                    i45++;
                    arrayList2 = arrayList2;
                    i44 = i46;
                }
                int i48 = i7;
                for (int i49 = i28; i49 < i48; i49++) {
                    int i50 = i8;
                    while (i50 < i44) {
                        position.set(i49, i50);
                        addRequestBlock(position, map4.get(position), loadData2.currentScaleDataMap, i5, i33, i19, bitmapRegionDecoder);
                        i50++;
                        i48 = i48;
                    }
                }
                int i51 = i11;
                while (i51 < i28) {
                    int i52 = i8;
                    while (i52 < i43) {
                        position.set(i51, i52);
                        i43 = i43;
                        addRequestBlock(position, map4.get(position), loadData2.currentScaleDataMap, i5, i33, i19, bitmapRegionDecoder);
                        i52++;
                        i51 = i51;
                    }
                    i43 = i43;
                    i51++;
                }
                int i53 = i11;
                while (i53 < i28) {
                    int i54 = i32;
                    while (i54 < i44) {
                        position.set(i53, i54);
                        addRequestBlock(position, map4.get(position), loadData2.currentScaleDataMap, i5, i33, i19, bitmapRegionDecoder);
                        i54++;
                        i53 = i53;
                    }
                    i53++;
                }
                map4.keySet().removeAll(loadData2.currentScaleDataMap.keySet());
                if (DEBUG) {
                    Log.d(str2, "preCurrentDataMap: " + map4.toString() + " needShowPositions：" + linkedList3);
                }
                recycleMap(map4);
                list.addAll(loadSmallDatas(loadData2, i5, linkedList3, i11, i28, i43, i32));
                list.addAll(arrayList2);
                if (DEBUG) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("detail current scale:");
                    sb4.append(i5);
                    sb4.append(" startRow:");
                    sb4.append(i11);
                    sb4.append(" endRow:");
                    sb4.append(i28);
                    sb4.append(" startCol:");
                    sb4.append(i43);
                    sb4.append(" endCol:");
                    sb4.append(i32);
                    sb4.append(" blockSize:");
                    sb4.append(i22);
                    sb4.append(" size:");
                    sb4.append(loadData2.currentScaleDataMap.size());
                    sb4.append(" small size:");
                    Map<Position, BlockData> map5 = loadData2.smallDataMap;
                    sb4.append(map5 == null ? "null" : Integer.valueOf(map5.size()));
                    Log.d(str2, sb4.toString());
                    Log.d(str2, "detail thumbnailScale:" + i29 + " cacheStartRow:" + i9 + " cacheEndRow:" + i48 + " cacheStartCol:" + i8 + " cacheEndCol:" + i44 + " draDataList.size:" + list.size());
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("detail imageRect:");
                    sb5.append(rect);
                    Log.d(str2, sb5.toString());
                    this.sparseIntArray.put(loadData2.currentScaleDataMap.size(), this.sparseIntArray.get(loadData2.currentScaleDataMap.size(), 0) + 1);
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append("detail 统计次数 ");
                    for (int i55 = 0; i55 < this.sparseIntArray.size(); i55++) {
                        sb6.append("size:" + this.sparseIntArray.keyAt(i55) + "->time:" + this.sparseIntArray.valueAt(i55) + ConstantUtils.PLACEHOLDER_STR_TWO);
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
        Iterator<Map.Entry<Position, BlockData>> it;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        String str;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        String str2;
        int i17;
        int i18;
        int i19;
        String str3;
        LoadData loadData2 = loadData;
        ArrayList arrayList = new ArrayList();
        String str4 = "Loader";
        if (DEBUG) {
            StringBuilder sb = new StringBuilder();
            sb.append("之前 loadData.largeDataMap :");
            Map<Position, BlockData> map = loadData2.smallDataMap;
            sb.append(map == null ? "null" : Integer.valueOf(map.size()));
            Log.d(str4, sb.toString());
        }
        Position position = new Position();
        Map<Position, BlockData> map2 = loadData2.smallDataMap;
        if (map2 != null && !map2.isEmpty()) {
            int i20 = i * 2;
            int i21 = i20 / i;
            int i22 = BASE_BLOCKSIZE * i;
            int i23 = i2 / 2;
            int i24 = i3 / 2;
            int i25 = i4 / 2;
            int i26 = i5 / 2;
            Iterator<Map.Entry<Position, BlockData>> it2 = loadData2.smallDataMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry<Position, BlockData> next = it2.next();
                Position key = next.getKey();
                BlockData value = next.getValue();
                if (DEBUG) {
                    StringBuilder sb2 = new StringBuilder();
                    it = it2;
                    sb2.append("cache add-- 遍历 largeDataMap position :");
                    sb2.append(key);
                    Log.d(str4, sb2.toString());
                } else {
                    it = it2;
                }
                cancelTask(value.task);
                loadData2.task = null;
                if (list.isEmpty()) {
                    it2 = it;
                } else {
                    if (value.bitmap == null || (i11 = key.row) < i23 || i11 > i24 || (i12 = key.col) < i25 || i12 > i26) {
                        i10 = i21;
                        i9 = i23;
                        i8 = i24;
                        i7 = i25;
                        i6 = i26;
                        str = str4;
                        it.remove();
                        recycleBlock(value);
                    } else {
                        int i27 = i11 * i21;
                        int i28 = i27 + i21;
                        int i29 = i12 * i21;
                        i9 = i23;
                        int i30 = i29 + i21;
                        i8 = i24;
                        int width = value.realImageRect.width();
                        i7 = i25;
                        int height = value.realImageRect.height();
                        i6 = i26;
                        int ceil = (int) Math.ceil((double) ((((float) BASE_BLOCKSIZE) * 1.0f) / ((float) i21)));
                        int i31 = i27;
                        int i32 = 0;
                        while (i31 < i28) {
                            int i33 = i32 * ceil;
                            if (i33 >= height) {
                                break;
                            }
                            int i34 = i29;
                            int i35 = 0;
                            while (true) {
                                if (i34 >= i30) {
                                    i13 = width;
                                    i14 = height;
                                    i15 = ceil;
                                    i16 = i29;
                                    str2 = str4;
                                    break;
                                }
                                int i36 = i35 * ceil;
                                if (i36 >= width) {
                                    str2 = str4;
                                    i13 = width;
                                    i14 = height;
                                    i15 = ceil;
                                    i16 = i29;
                                    break;
                                }
                                position.set(i31, i34);
                                if (list.remove(position)) {
                                    int i37 = i36 + ceil;
                                    int i38 = i33 + ceil;
                                    if (i37 > width) {
                                        i37 = width;
                                    }
                                    i19 = width;
                                    if (i38 > height) {
                                        i38 = height;
                                    }
                                    DrawData acquire = this.drawDataPool.acquire();
                                    if (acquire == null) {
                                        acquire = new DrawData();
                                    }
                                    i18 = height;
                                    acquire.bitmap = value.bitmap;
                                    Rect rect = acquire.imageRect;
                                    i17 = ceil;
                                    rect.left = i34 * i22;
                                    rect.top = i31 * i22;
                                    rect.right = rect.left + ((i37 - i36) * i20);
                                    rect.bottom = rect.top + ((i38 - i33) * i20);
                                    acquire.srcRect.set(i36, i33, i37, i38);
                                    acquire.bitmap = value.bitmap;
                                    arrayList.add(acquire);
                                    if (DEBUG) {
                                        str3 = str4;
                                        Log.d(str3, "cache add--添加  smallDataMap position :" + key + " 到 当前currentScalePosition:" + position + " src:" + acquire.srcRect + "w:" + acquire.srcRect.width() + " h:" + acquire.srcRect.height() + " imageRect:" + acquire.imageRect + " w:" + acquire.imageRect.width() + " h:" + acquire.imageRect.height());
                                    } else {
                                        str3 = str4;
                                    }
                                } else {
                                    str3 = str4;
                                    i19 = width;
                                    i18 = height;
                                    i17 = ceil;
                                }
                                i34++;
                                i35++;
                                str4 = str3;
                                i30 = i30;
                                i29 = i29;
                                width = i19;
                                height = i18;
                                ceil = i17;
                            }
                            i31++;
                            i32++;
                            str4 = str2;
                            i28 = i28;
                            i21 = i21;
                            i30 = i30;
                            i29 = i16;
                            width = i13;
                            height = i14;
                            ceil = i15;
                        }
                        str = str4;
                        i10 = i21;
                    }
                    loadData2 = loadData;
                    it2 = it;
                    i24 = i8;
                    i25 = i7;
                    i26 = i6;
                    str4 = str;
                    i21 = i10;
                    i23 = i9;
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

    static int dip2px(Context context2, float f) {
        return (int) ((f * context2.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* access modifiers changed from: package-private */
    public int getWidth() {
        LoadData loadData = this.mLoadData;
        if (loadData == null) {
            return 0;
        }
        return loadData.imageWidth;
    }

    /* access modifiers changed from: package-private */
    public int getHeight() {
        LoadData loadData = this.mLoadData;
        if (loadData == null) {
            return 0;
        }
        return loadData.imageHeight;
    }

    /* access modifiers changed from: private */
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

    /* access modifiers changed from: private */
    public static class BlockData {
        Bitmap bitmap;
        Position position;
        Rect realImageRect = new Rect();
        TaskQueue.Task task;

        BlockData() {
        }

        BlockData(Position position2) {
            this.position = position2;
        }
    }

    /* access modifiers changed from: package-private */
    public static class DrawData {
        Bitmap bitmap;
        Rect imageRect = new Rect();
        Rect srcRect = new Rect();

        DrawData() {
        }
    }

    /* access modifiers changed from: private */
    public static class Position {
        int col;
        int row;

        Position() {
        }

        Position(int i, int i2) {
            this.row = i;
            this.col = i2;
        }

        /* access modifiers changed from: package-private */
        public Position set(int i, int i2) {
            this.row = i;
            this.col = i2;
            return this;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Position)) {
                return false;
            }
            Position position = (Position) obj;
            if (this.row == position.row && this.col == position.col) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return ((629 + this.row) * 37) + this.col;
        }

        public String toString() {
            return "row:" + this.row + " col:" + this.col;
        }
    }

    /* access modifiers changed from: private */
    public static class LoadImageInfoTask extends TaskQueue.Task {
        private volatile BitmapRegionDecoder decoder;

        /* renamed from: e */
        private volatile Exception f1858e;
        private volatile int imageHeight;
        private LoadData imageInfo;
        private volatile int imageWidth;
        private BitmapDecoderFactory mFactory = this.imageInfo.mFactory;
        private OnImageLoadListener onImageLoadListener;
        private OnLoadStateChangeListener onLoadStateChangeListener;

        LoadImageInfoTask(LoadData loadData, OnImageLoadListener onImageLoadListener2, OnLoadStateChangeListener onLoadStateChangeListener2) {
            this.imageInfo = loadData;
            this.onImageLoadListener = onImageLoadListener2;
            this.onLoadStateChangeListener = onLoadStateChangeListener2;
            if (BlockImageLoader.DEBUG) {
                Log.d("Loader", "start LoadImageInfoTask:imageW:" + this.imageWidth + " imageH:" + this.imageHeight);
            }
        }

        /* access modifiers changed from: protected */
        public void onPreExecute() {
            super.onPreExecute();
            OnLoadStateChangeListener onLoadStateChangeListener2 = this.onLoadStateChangeListener;
            if (onLoadStateChangeListener2 != null) {
                onLoadStateChangeListener2.onLoadStart(0, null);
            }
        }

        /* access modifiers changed from: protected */
        @Override // com.shizhefei.view.largeimage.TaskQueue.Task
        public void doInBackground() {
            try {
                this.decoder = this.mFactory.made();
                this.imageWidth = this.decoder.getWidth();
                this.imageHeight = this.decoder.getHeight();
                if (BlockImageLoader.DEBUG) {
                    Log.d("Loader", "LoadImageInfoTask doInBackground");
                }
            } catch (Exception e) {
                e.printStackTrace();
                this.f1858e = e;
            }
        }

        /* access modifiers changed from: protected */
        @Override // com.shizhefei.view.largeimage.TaskQueue.Task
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

        /* access modifiers changed from: protected */
        @Override // com.shizhefei.view.largeimage.TaskQueue.Task
        public void onPostExecute() {
            super.onPostExecute();
            if (BlockImageLoader.DEBUG) {
                Log.d("Loader", "onPostExecute LoadImageInfoTask:" + this.f1858e + " imageW:" + this.imageWidth + " imageH:" + this.imageHeight + " e:" + this.f1858e);
            }
            this.imageInfo.task = null;
            if (this.f1858e == null) {
                this.imageInfo.imageWidth = this.imageWidth;
                this.imageInfo.imageHeight = this.imageHeight;
                this.imageInfo.mDecoder = this.decoder;
                this.onImageLoadListener.onLoadImageSize(this.imageWidth, this.imageHeight);
            } else {
                this.onImageLoadListener.onLoadFail(this.f1858e);
            }
            OnLoadStateChangeListener onLoadStateChangeListener2 = this.onLoadStateChangeListener;
            if (onLoadStateChangeListener2 != null) {
                onLoadStateChangeListener2.onLoadFinished(0, null, this.f1858e == null, this.f1858e);
            }
            this.onLoadStateChangeListener = null;
            this.onImageLoadListener = null;
            this.mFactory = null;
            this.imageInfo = null;
        }
    }

    /* access modifiers changed from: private */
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

        LoadBlockTask(Position position2, BlockData blockData2, int i, int i2, int i3, BitmapRegionDecoder bitmapRegionDecoder, OnImageLoadListener onImageLoadListener2, OnLoadStateChangeListener onLoadStateChangeListener2) {
            this.blockData = blockData2;
            this.scale = i;
            this.position = position2;
            this.imageWidth = i2;
            this.imageHeight = i3;
            this.decoder = bitmapRegionDecoder;
            this.onImageLoadListener = onImageLoadListener2;
            this.onLoadStateChangeListener = onLoadStateChangeListener2;
            if (BlockImageLoader.DEBUG) {
                Log.d("Loader", "start LoadBlockTask position:" + position2 + " currentScale:" + i);
            }
        }

        /* access modifiers changed from: protected */
        public void onPreExecute() {
            super.onPreExecute();
            OnLoadStateChangeListener onLoadStateChangeListener2 = this.onLoadStateChangeListener;
            if (onLoadStateChangeListener2 != null) {
                onLoadStateChangeListener2.onLoadStart(2, this.position);
            }
        }

        /* access modifiers changed from: protected */
        @Override // com.shizhefei.view.largeimage.TaskQueue.Task
        public void doInBackground() {
            if (BlockImageLoader.DEBUG) {
                Log.d("Loader", "doInBackground：" + Thread.currentThread() + ConstantUtils.PLACEHOLDER_STR_ONE + Thread.currentThread().getId());
            }
            int i = BlockImageLoader.BASE_BLOCKSIZE * this.scale;
            Position position2 = this.position;
            int i2 = position2.col * i;
            int i3 = i2 + i;
            int i4 = position2.row * i;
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
            } catch (OutOfMemoryError e) {
                e.printStackTrace();
                this.throwable = e;
            } catch (Exception e2) {
                if (BlockImageLoader.DEBUG) {
                    Log.d("Loader", this.position.toString() + ConstantUtils.PLACEHOLDER_STR_ONE + this.clipImageRect.toShortString());
                }
                this.throwable = e2;
                e2.printStackTrace();
            }
        }

        /* access modifiers changed from: protected */
        @Override // com.shizhefei.view.largeimage.TaskQueue.Task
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

        /* access modifiers changed from: protected */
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
                OnImageLoadListener onImageLoadListener2 = this.onImageLoadListener;
                if (onImageLoadListener2 != null) {
                    onImageLoadListener2.onBlockImageLoadFinished();
                }
            }
            OnLoadStateChangeListener onLoadStateChangeListener2 = this.onLoadStateChangeListener;
            if (onLoadStateChangeListener2 != null) {
                Position position2 = this.position;
                if (this.throwable == null) {
                    z = true;
                }
                onLoadStateChangeListener2.onLoadFinished(2, position2, z, this.throwable);
            }
            this.decoder = null;
            this.blockData = null;
            this.onImageLoadListener = null;
            this.onLoadStateChangeListener = null;
            this.position = null;
        }
    }

    /* access modifiers changed from: private */
    public static Bitmap acquireBitmap() {
        Bitmap acquire = bitmapPool.acquire();
        if (acquire != null) {
            return acquire;
        }
        int i = BASE_BLOCKSIZE;
        return Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
    }

    /* access modifiers changed from: private */
    public static class LoadThumbnailTask extends TaskQueue.Task {
        private volatile Bitmap bitmap;
        private BitmapRegionDecoder decoder;
        private int imageHeight;
        private int imageWidth;
        private LoadData loadData;
        private OnImageLoadListener onImageLoadListener;
        private OnLoadStateChangeListener onLoadStateChangeListener;
        private int scale;
        private volatile Throwable throwable;

        LoadThumbnailTask(LoadData loadData2, BitmapRegionDecoder bitmapRegionDecoder, int i, int i2, int i3, OnImageLoadListener onImageLoadListener2, OnLoadStateChangeListener onLoadStateChangeListener2) {
            this.loadData = loadData2;
            this.scale = i;
            this.imageWidth = i2;
            this.imageHeight = i3;
            this.decoder = bitmapRegionDecoder;
            this.onImageLoadListener = onImageLoadListener2;
            this.onLoadStateChangeListener = onLoadStateChangeListener2;
            if (BlockImageLoader.DEBUG) {
                Log.d("Loader", "LoadThumbnailTask LoadThumbnailTask thumbnailScale:" + i);
            }
        }

        /* access modifiers changed from: protected */
        public void onPreExecute() {
            super.onPreExecute();
            OnLoadStateChangeListener onLoadStateChangeListener2 = this.onLoadStateChangeListener;
            if (onLoadStateChangeListener2 != null) {
                onLoadStateChangeListener2.onLoadStart(1, null);
            }
        }

        /* access modifiers changed from: protected */
        @Override // com.shizhefei.view.largeimage.TaskQueue.Task
        public void doInBackground() {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = this.scale;
            try {
                this.bitmap = this.decoder.decodeRegion(new Rect(0, 0, this.imageWidth, this.imageHeight), options);
            } catch (OutOfMemoryError e) {
                e.printStackTrace();
                this.throwable = e;
            } catch (Exception e2) {
                e2.printStackTrace();
                this.throwable = e2;
            }
        }

        /* access modifiers changed from: protected */
        @Override // com.shizhefei.view.largeimage.TaskQueue.Task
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

        /* access modifiers changed from: protected */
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
                OnImageLoadListener onImageLoadListener2 = this.onImageLoadListener;
                if (onImageLoadListener2 != null) {
                    onImageLoadListener2.onBlockImageLoadFinished();
                }
            }
            OnLoadStateChangeListener onLoadStateChangeListener2 = this.onLoadStateChangeListener;
            if (onLoadStateChangeListener2 != null) {
                onLoadStateChangeListener2.onLoadFinished(1, null, this.throwable == null, this.throwable);
            }
            this.onImageLoadListener = null;
            this.onLoadStateChangeListener = null;
            this.loadData = null;
            this.decoder = null;
        }
    }
}
