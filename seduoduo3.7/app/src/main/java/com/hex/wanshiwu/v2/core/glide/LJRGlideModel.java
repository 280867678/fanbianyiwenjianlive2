package com.hex.wanshiwu.v2.core.glide;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Registry;
import com.bumptech.glide.annotation.GlideModule;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.module.AppGlideModule;
import com.hex.wanshiwu.v2.core.glide.base64.Base64ModelLoader;
import com.hex.wanshiwu.v2.core.glide.lsj.LSJModelLoader;
import com.hex.wanshiwu.v2.core.glide.meimeng.MeiMengModelLoader;
import com.hex.wanshiwu.v2.core.glide.nana.NaNaModelLoader;
import com.hex.wanshiwu.v2.core.glide.okhttp.SSLIgnoreModelLoader;
import com.hex.wanshiwu.v2.core.glide.p346bl.BLModelLoader;
import com.hex.wanshiwu.v2.core.glide.p347fg.FGModelLoader;
import com.hex.wanshiwu.v2.core.glide.p348hx.HXModelLoader;
import com.hex.wanshiwu.v2.core.glide.p349ks.KSModelLoader;
import com.hex.wanshiwu.v2.core.glide.p350md.MDModelLoader;
import com.hex.wanshiwu.v2.core.glide.p351qk.QKModelLoader;
import com.hex.wanshiwu.v2.core.glide.riye.RiYeModelLoader;
import com.hex.wanshiwu.v2.core.glide.tianmei_fake.TianMeiFakeModelLoader;
import com.hex.wanshiwu.v2.core.glide.xiongmao.XiongMaoModelLoader;
import com.hex.wanshiwu.v2.core.glide.yabo.YaBoYuLeModelLoader;
import com.hex.wanshiwu.v2.core.glide.youshou.YouShouModelLoader;
import java.io.InputStream;
import java.nio.ByteBuffer;

@GlideModule
/* renamed from: com.hex.wanshiwu.v2.core.glide.LJRGlideModel */
/* loaded from: classes2.dex */
public class LJRGlideModel extends AppGlideModule {
    @Override // com.bumptech.glide.module.LibraryGlideModule, com.bumptech.glide.module.RegistersComponents
    /* renamed from: a */
    public void mo14600a(@NonNull Context context, @NonNull Glide glide, @NonNull Registry registry) {
        registry.m33160b(String.class, ByteBuffer.class, new MeiMengModelLoader.Factory());
        registry.m33160b(String.class, ByteBuffer.class, new LSJModelLoader.Factory());
        registry.m33160b(String.class, ByteBuffer.class, new YouShouModelLoader.Factory());
        registry.m33160b(String.class, ByteBuffer.class, new RiYeModelLoader.Factory());
        registry.m33160b(String.class, ByteBuffer.class, new XiongMaoModelLoader.Factory());
        registry.m33160b(String.class, ByteBuffer.class, new YaBoYuLeModelLoader.Factory());
        registry.m33160b(String.class, ByteBuffer.class, new BLModelLoader.Factory());
        registry.m33160b(String.class, ByteBuffer.class, new QKModelLoader.Factory());
        registry.m33160b(String.class, InputStream.class, new TianMeiFakeModelLoader.Factory());
        registry.m33160b(String.class, ByteBuffer.class, new NaNaModelLoader.Factory());
        registry.m33160b(String.class, ByteBuffer.class, new HXModelLoader.Factory());
        registry.m33160b(String.class, ByteBuffer.class, new FGModelLoader.Factory());
        registry.m33160b(String.class, ByteBuffer.class, new MDModelLoader.Factory());
        registry.m33160b(String.class, ByteBuffer.class, new KSModelLoader.Factory());
        registry.m33160b(String.class, ByteBuffer.class, new KSModelLoader.Factory());
        registry.m33160b(String.class, ByteBuffer.class, new Base64ModelLoader.Factory());
        registry.m33157c(GlideUrl.class, InputStream.class, new SSLIgnoreModelLoader.Factory());
    }
}
