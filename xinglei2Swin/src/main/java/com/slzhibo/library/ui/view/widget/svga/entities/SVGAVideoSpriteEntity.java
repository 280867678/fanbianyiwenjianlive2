package com.slzhibo.library.ui.view.widget.svga.entities;

import com.slzhibo.library.ui.view.widget.svga.proto.FrameEntity;
import com.slzhibo.library.ui.view.widget.svga.proto.SpriteEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAVideoSpriteEntity;", "", "obj", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "Lcom/slzhibo/library/ui/view/widget/svga/proto/SpriteEntity;", "(Lcom/slzhibo/library/ui/view/widget/svga/proto/SpriteEntity;)V", "frames", "", "Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAVideoSpriteFrameEntity;", "getFrames", "()Ljava/util/List;", "imageKey", "", "getImageKey", "()Ljava/lang/String;", "matteKey", "getMatteKey", "TomatoLiveLibrary_zmRelease"}, k = 1, mv = {1, 4, 0})
public final class SVGAVideoSpriteEntity {
    @NotNull
    private final List<SVGAVideoSpriteFrameEntity> frames;
    @Nullable
    private final String imageKey;
    @Nullable
    private final String matteKey;

    @Nullable
    public final String getImageKey() {
        return this.imageKey;
    }

    @Nullable
    public final String getMatteKey() {
        return this.matteKey;
    }

    @NotNull
    public final List<SVGAVideoSpriteFrameEntity> getFrames() {
        return this.frames;
    }

    public SVGAVideoSpriteEntity(@NotNull JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "obj");
        this.imageKey = jSONObject.optString("imageKey");
        this.matteKey = jSONObject.optString("matteKey");
        Iterable arrayList = new ArrayList();
        jSONObject = jSONObject.optJSONArray("frames");
        if (jSONObject != null) {
            int length = jSONObject.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = jSONObject.optJSONObject(i);
                if (optJSONObject != null) {
                    SVGAVideoSpriteFrameEntity sVGAVideoSpriteFrameEntity = new SVGAVideoSpriteFrameEntity(optJSONObject);
                    if ((sVGAVideoSpriteFrameEntity.getShapes().isEmpty() ^ 1) != 0 && ((SVGAVideoShapeEntity) CollectionsKt.first(sVGAVideoSpriteFrameEntity.getShapes())).isKeep() && arrayList.size() > 0) {
                        sVGAVideoSpriteFrameEntity.setShapes(((SVGAVideoSpriteFrameEntity) CollectionsKt.last(arrayList)).getShapes());
                    }
                    arrayList.add(sVGAVideoSpriteFrameEntity);
                }
            }
        }
        this.frames = CollectionsKt.toList(arrayList);
    }

    public SVGAVideoSpriteEntity(@NotNull SpriteEntity spriteEntity) {
        List arrayList;
        Intrinsics.checkNotNullParameter(spriteEntity, "obj");
        this.imageKey = spriteEntity.imageKey;
        this.matteKey = spriteEntity.matteKey;
        SpriteEntity<FrameEntity> spriteEntity2 = spriteEntity.frames;
        if (spriteEntity2 != null) {
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(spriteEntity2, 10));
            SVGAVideoSpriteFrameEntity sVGAVideoSpriteFrameEntity = null;
            for (FrameEntity frameEntity : spriteEntity2) {
                Intrinsics.checkNotNullExpressionValue(frameEntity, "it");
                SVGAVideoSpriteFrameEntity sVGAVideoSpriteFrameEntity2 = new SVGAVideoSpriteFrameEntity(frameEntity);
                if (!((sVGAVideoSpriteFrameEntity2.getShapes().isEmpty() ^ 1) == 0 || !((SVGAVideoShapeEntity) CollectionsKt.first(sVGAVideoSpriteFrameEntity2.getShapes())).isKeep() || sVGAVideoSpriteFrameEntity == null)) {
                    sVGAVideoSpriteFrameEntity2.setShapes(sVGAVideoSpriteFrameEntity.getShapes());
                }
                arrayList.add(sVGAVideoSpriteFrameEntity2);
                sVGAVideoSpriteFrameEntity = sVGAVideoSpriteFrameEntity2;
            }
        } else {
            arrayList = CollectionsKt.emptyList();
        }
        this.frames = arrayList;
    }
}
