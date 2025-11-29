package com.qq.ssw.v2.core.glide;

import android.content.Context;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Objects;
import tencent.p033ad.YouShouModelLoader;
import tencent.p085c2.Glide;
import tencent.p085c2.GlideBuilder;
import tencent.p085c2.Registry;
import tencent.p284ic.BangBangTangModelLoader;
import tencent.p315jc.Base64ModelLoader;
import tencent.p346kc.BLModelLoader;
import tencent.p377lc.FGModelLoader;
import tencent.p408mc.HXModelLoader;
import tencent.p429n2.GlideUrl;
import tencent.p439nc.KSModelLoader;
import tencent.p470oc.KuaiGouModelLoader;
import tencent.p501pc.LSJModelLoader;
import tencent.p532qc.MDModelLoader;
import tencent.p563rc.MeiMengModelLoader;
import tencent.p594sc.NaNaModelLoader;
import tencent.p625tc.SSLIgnoreModelLoader;
import tencent.p656uc.QKModelLoader;
import tencent.p687vc.RiYeModelLoader;
import tencent.p718wc.TianMeiFakeModelLoader;
import tencent.p739x2.AppGlideModule;
import tencent.p749xc.XiaoHuangShuModelLoader;
import tencent.p780yc.XiongMaoModelLoader;
import tencent.p811zc.YaBoYuLeModelLoader;

/* renamed from: com.qq.ssw.v2.core.glide.LJRGlideModel */
/* loaded from: classes.dex */
public class LJRGlideModel extends AppGlideModule {
    @Override // tencent.p739x2.AppGlideModule, tencent.p739x2.AppliesOptions
    /* renamed from: a */
    public void mo1629a(Context context, GlideBuilder dVar) {
        Objects.requireNonNull(dVar);
        dVar.f6436l = 6;
    }

    @Override // tencent.p739x2.LibraryGlideModule, tencent.p739x2.RegistersComponents
    /* renamed from: b */
    public void mo1626b(Context context, Glide cVar, Registry hVar) {
        hVar.m9542g(String.class, ByteBuffer.class, new MeiMengModelLoader.C5147a());
        hVar.m9542g(String.class, ByteBuffer.class, new LSJModelLoader.C4309a());
        hVar.m9542g(String.class, ByteBuffer.class, new YouShouModelLoader.C0870a());
        hVar.m9542g(String.class, ByteBuffer.class, new RiYeModelLoader.C5855a());
        hVar.m9542g(String.class, ByteBuffer.class, new XiongMaoModelLoader.C6982a());
        hVar.m9542g(String.class, ByteBuffer.class, new YaBoYuLeModelLoader.C7206a());
        hVar.m9542g(String.class, ByteBuffer.class, new BLModelLoader.C2886a());
        hVar.m9542g(String.class, ByteBuffer.class, new QKModelLoader.C5586a());
        hVar.m9542g(String.class, ByteBuffer.class, new TianMeiFakeModelLoader.C6185a());
        hVar.m9542g(String.class, ByteBuffer.class, new NaNaModelLoader.C5272a());
        hVar.m9542g(String.class, ByteBuffer.class, new XiaoHuangShuModelLoader.C6752a());
        hVar.m9542g(String.class, ByteBuffer.class, new BangBangTangModelLoader.C2389a());
        hVar.m9542g(String.class, ByteBuffer.class, new HXModelLoader.C3229a());
        hVar.m9542g(String.class, ByteBuffer.class, new FGModelLoader.C3074a());
        hVar.m9542g(String.class, ByteBuffer.class, new MDModelLoader.C4591a());
        hVar.m9542g(String.class, ByteBuffer.class, new KSModelLoader.C3431a());
        hVar.m9542g(String.class, ByteBuffer.class, new KSModelLoader.C3431a());
        hVar.m9542g(String.class, ByteBuffer.class, new TianMeiFakeModelLoader.C6185a());
        hVar.m9542g(String.class, ByteBuffer.class, new KuaiGouModelLoader.C4104a());
        hVar.m9542g(String.class, ByteBuffer.class, new Base64ModelLoader.C2641a());
        hVar.m9539j(GlideUrl.class, InputStream.class, new SSLIgnoreModelLoader.C5443a());
    }
}
