package com.umeng.analytics.pro;

import tencent.p583s1.outline;

/* renamed from: com.umeng.analytics.pro.h */
/* loaded from: classes.dex */
public class UMLogAnalytics {

    /* renamed from: A */
    public static final String f3646A = "MobclickAgent.setSecret方法参数secretkey不能为null，也不能为空字符串。|secretkey参数必须是非空 字符串。";

    /* renamed from: B */
    public static final String f3647B = "统计SDK常见问题索引贴 详见链接 http://developer.umeng.com/docs/66650/cate/66650";

    /* renamed from: H */
    public static final String f3653H = "检测到进入页面生命周期时尚未完成SDK初始化，请检查是否未在Application.onCreate函数中执行SDK初始化函数。";

    /* renamed from: N */
    public static final String f3659N = "MobclickAgent.onDeepLinkReceived方法Context参数不能为null。|参数Context需要指定ApplicationContext值。";

    /* renamed from: O */
    public static final String f3660O = "MobclickAgent.onDeepLinkReceived方法link参数不能为null，也不能为空字符串。|参数link必须为非空字符串。";

    /* renamed from: P */
    public static final String f3661P = "MobclickAgent.onDeepLinkReceived方法link参数长度超过限制。|参数link长度不能超过1024字符。";

    /* renamed from: z */
    public static final String f3746z = "MobclickAgent.setSecret方法参数context不能为null|参数Context需要指定ApplicationContext值。";

    /* renamed from: a */
    public static final String f3672a = outline.m3660F("66946", outline.m3646T("事件属性集合参数为空|onEvent接口必须传入非空的属性集合。详见问题链接 "));

    /* renamed from: b */
    public static final String f3722b = outline.m3660F("66946", outline.m3646T("事件ID和保留字冲突|onEvent接口传入的事件ID不能和保留字冲突。详见问题链接 "));

    /* renamed from: c */
    public static final String f3723c = outline.m3660F("66946", outline.m3646T("事件ID为null或者为空字符串|onEvent接口传入的事件ID不能为null，也不能为空字符串。详见问题链接 "));

    /* renamed from: d */
    public static final String f3724d = outline.m3660F("66946", outline.m3646T("事件属性集合map没有加入K-V值|事件属性集合参数map必须添加K-V值。详见问题链接 "));

    /* renamed from: e */
    public static final String f3725e = outline.m3660F("66946", outline.m3646T("事件属性集合map中key值和保留字冲突|事件属性集合map中key值不能和保留字冲突。详见问题链接 "));

    /* renamed from: f */
    public static final String f3726f = outline.m3660F("66946", outline.m3646T("事件ID为null或者长度超过限制|事件ID不能为null、空串，且长度不能超过128个字符。详见问题链接 "));

    /* renamed from: g */
    public static final String f3727g = outline.m3660F("66946", outline.m3646T("事件属性集合参数为空或者事件属性集合map没有加入K-V值|事件属性集合参数map必须添加K-V值。详见问题链接 "));

    /* renamed from: h */
    public static final String f3728h = outline.m3660F("66946", outline.m3646T("事件属性集合map中key非法|事件属性集合参数map中key不能为非法的。详见问题链接 "));

    /* renamed from: i */
    public static final String f3729i = outline.m3660F("66946", outline.m3646T("事件属性集合map中value为null|事件属性集合参数map中value不能为null。详见问题链接 "));

    /* renamed from: j */
    public static final String f3730j = outline.m3660F("66946", outline.m3646T("事件属性集合map中value长度超过限制|事件属性集合参数map中value如果为字符串时，其长度不能超过256个字符。详见问题链接 "));

    /* renamed from: k */
    public static final String f3731k = outline.m3660F("66946", outline.m3646T("事件标签为null或者为空字符串|onEvent接口传入的事件标签不能为null，也不能为空字符串。详见问题链接 "));

    /* renamed from: l */
    public static final String f3732l = outline.m3660F("66946", outline.m3646T("事件ID为null或者长度超过限制，或事件标签长度超过限制|事件ID不能为null、空串，且长度不能超过128个字符。事件标签长度不能超过256个字符。详见问题链接 "));

    /* renamed from: m */
    public static final String f3733m = outline.m3660F("66946", outline.m3646T("事件ID和保留字冲突|onEvent接口传入的事件ID不能和保留字冲突。详见问题链接 "));

    /* renamed from: n */
    public static final String f3734n = outline.m3660F("66948", outline.m3646T("MobclickAgent.onResume接口参数不能为null|MobclickAgent.onResume接口参数应该传入当前Activity的上下文。详见问题链接 "));

    /* renamed from: o */
    public static final String f3735o = outline.m3660F("66948", outline.m3646T("MobclickAgent.onResume接口参数不是Activity的上下文|MobclickAgent.onResume接口参数应该传入当前Activity的上下文。详见问题链接 "));

    /* renamed from: p */
    public static final String f3736p = outline.m3660F("66948", outline.m3646T("MobclickAgent.onPause接口参数不能为null|MobclickAgent.onPause接口参数应该传入当前Activity的上下文。详见问题链接 "));

    /* renamed from: q */
    public static final String f3737q = outline.m3660F("66948", outline.m3646T("MobclickAgent.onPause接口参数不是Activity的上下文|MobclickAgent.onPause接口参数应该传入当前Activity的上下文。详见问题链接 "));

    /* renamed from: r */
    public static final String f3738r = outline.m3660F("66948", outline.m3646T("@ 遗漏了Mobclick.onResume函数调用|每个Activity的onResume中都必须调用MobclickAgent.onResume。详见问题链接 "));

    /* renamed from: s */
    public static final String f3739s = outline.m3660F("66948", outline.m3646T("@ 遗漏了Mobclick.onPaused函数调用|每个Activity的onPaused中都必须调用MobclickAgent.onPaused。详见问题链接 "));

    /* renamed from: t */
    public static final String f3740t = outline.m3660F("66951", outline.m3646T("MobclickAgent.onProfileSignIn接口参数 账号ID 不能为null|账号ID不能为空。详见问题链接 "));

    /* renamed from: u */
    public static final String f3741u = outline.m3660F("66951", outline.m3646T("MobclickAgent.onProfileSignIn接口参数 账号ID 长度超过限制|账号ID 长度不能超过64个字符。详见问题链接 "));

    /* renamed from: v */
    public static final String f3742v = outline.m3660F("66951", outline.m3646T("MobclickAgent.onProfileSignIn接口参数 账号来源 长度超过限制|账号来源 长度不能超过32个字符。详见问题链接 "));

    /* renamed from: w */
    public static final String f3743w = outline.m3660F("66971", outline.m3646T("MobclickAgent.reportError方法参数context不能为null|参数Context需要指定ApplicationContext值。详见问题链接 "));

    /* renamed from: x */
    public static final String f3744x = outline.m3660F("66971", outline.m3646T("MobclickAgent.reportError方法参数error不能为null，也不能为空字符串。|error参数必须是非空字符串。详见问题链接 "));

    /* renamed from: y */
    public static final String f3745y = outline.m3660F("66971", outline.m3646T("MobclickAgent.reportError方法 Context和Throwable参数都不能为空。|参数Context需要指定ApplicationContext值，Throwable参数传入捕获到的异常对象。详见问题链接 "));

    /* renamed from: C */
    public static final String f3648C = outline.m3660F("66975", outline.m3646T("MobclickAgent.onPageStart方法参数不能为null，也不能为空字符串。|参数viewName必须为非空字符串。详见链接 "));

    /* renamed from: D */
    public static final String f3649D = outline.m3660F("66975", outline.m3646T("MobclickAgent.onPageEnd方法参数不能为null，也不能为空字符串。|参数viewName必须为非空 字符串。详见链接 "));

    /* renamed from: E */
    public static final String f3650E = outline.m3660F("66975", outline.m3646T("对于页面@，onPageStart和onPageEnd调用对的参数不一致。|对于同一个页面，请先调用onPageStart，再调用onPageEnd。详见链接 "));

    /* renamed from: F */
    public static final String f3651F = outline.m3660F("66975", outline.m3646T("对于页面@，请确保先依序成对调用onPageStart，onPageEnd接口，再调用onPageStart接口对其它页面进行统计。|对于任意一个页面，必须依序成对调用onPageStart以及onPageEnd，不能有遗漏。详见链接 "));

    /* renamed from: G */
    public static final String f3652G = outline.m3660F("66975", outline.m3646T("对于页面@，请检查是否遗漏onPageStart接口调用。|对于任意一个页面，必须依序成对调用onPageStart以及onPageEnd，不能有遗漏。详见链接 "));

    /* renamed from: I */
    public static final String f3654I = outline.m3660F("66976", outline.m3646T("当前发送策略为：启动时发送。详见链接 "));

    /* renamed from: J */
    public static final String f3655J = outline.m3660F("66976", outline.m3646T("当前发送策略为: 间隔发送。间隔时间为：@秒。详见链接 "));

    /* renamed from: K */
    public static final String f3656K = outline.m3660F("66976", outline.m3646T("当前发送策略为: 集成测试。但是SDK未切换到调试模式，所以后台设置未生效。|如想切换到集成测试发送策略，请调用UMConfigure.setLogEnabled(true)将SDK切换到调试模式。详见链接 "));

    /* renamed from: L */
    public static final String f3657L = outline.m3660F("66976", outline.m3646T("当前发送策略为：集成测试。详见链接 "));

    /* renamed from: M */
    public static final String f3658M = outline.m3660F("66976", outline.m3646T("当前发送策略为: 准实时发送。间隔时间为：@秒。详见链接 "));

    /* renamed from: Q */
    public static final String f3662Q = outline.m3660F("66978", outline.m3646T("发送数据时发生java.net.UnknownHostException异常|友盟后端对设备端证书验证失败。请确保设备端没有运行抓包代理类程序。详见链接 "));

    /* renamed from: R */
    public static final String f3663R = outline.m3660F("66978", outline.m3646T("发送数据时发生javax.net.sslHandshakeException异常|导致友盟后端域名解析失败。请检查系统DNS服务器配置是否正确。详见链接 "));

    /* renamed from: S */
    public static final String f3664S = outline.m3660F("67310", outline.m3646T("track接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接："));

    /* renamed from: T */
    public static final String f3665T = outline.m3660F("67310", outline.m3646T("registerSuperProperty接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接："));

    /* renamed from: U */
    public static final String f3666U = outline.m3660F("67310", outline.m3646T("unregisterSuperProperty接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接："));

    /* renamed from: V */
    public static final String f3667V = outline.m3660F("67310", outline.m3646T("getSuperProperty接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接: "));

    /* renamed from: W */
    public static final String f3668W = outline.m3660F("67310", outline.m3646T("getSuperProperties接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接："));

    /* renamed from: X */
    public static final String f3669X = outline.m3660F("67310", outline.m3646T("clearSuperProperties接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接："));

    /* renamed from: Y */
    public static final String f3670Y = outline.m3660F("67310", outline.m3646T("setFirstLaunchEvent接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接："));

    /* renamed from: Z */
    public static final String f3671Z = outline.m3660F("67310", outline.m3646T("registerPreProperties接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接："));

    /* renamed from: aa */
    public static final String f3696aa = outline.m3660F("67310", outline.m3646T("unregisterPreProperty接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接："));

    /* renamed from: ab */
    public static final String f3697ab = outline.m3660F("67310", outline.m3646T("clearPreProperties接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接："));

    /* renamed from: ac */
    public static final String f3698ac = outline.m3660F("67310", outline.m3646T("getPreProperties接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接："));

    /* renamed from: ad */
    public static final String f3699ad = outline.m3660F("67311", outline.m3646T("eventName为空，请检查|eventName参数不能为空，详见问题连接："));

    /* renamed from: ae */
    public static final String f3700ae = outline.m3660F("67311", outline.m3646T("请注意：map为空|track接口的参数说明，详见问题连接："));

    /* renamed from: af */
    public static final String f3701af = outline.m3660F("67312", outline.m3646T("context参数为空｜context参数不能为空，详见问题连接："));

    /* renamed from: ag */
    public static final String f3702ag = outline.m3660F("67312", outline.m3646T("propertyName参数或propertyValue参数为空｜propertyName、propertyValue参数不能为空，详见问题连接："));

    /* renamed from: ah */
    public static final String f3703ah = outline.m3660F("67313", outline.m3646T("context参数为空|context参数不能为空，详见问题连接："));

    /* renamed from: ai */
    public static final String f3704ai = outline.m3660F("67316", outline.m3646T("context参数为空|context参数不能为空，详见问题连接："));

    /* renamed from: aj */
    public static final String f3705aj = outline.m3660F("67318", outline.m3646T("context参数为空|context参数不能为空，详见问题连接："));

    /* renamed from: ak */
    public static final String f3706ak = outline.m3660F("67318", outline.m3646T("trackID参数为空|trackID参数不能为空，详见问题连接："));

    /* renamed from: al */
    public static final String f3707al = outline.m3660F("67319", outline.m3646T("context参数为空|context参数不能为空，详见问题连接："));

    /* renamed from: am */
    public static final String f3708am = outline.m3660F("67319", outline.m3646T("propertics参数为空|propertics参数不能为空，详见问题连接："));

    /* renamed from: an */
    public static final String f3709an = outline.m3660F("67320", outline.m3646T("context参数为空|context参数不能为空，详见问题连接："));

    /* renamed from: ao */
    public static final String f3710ao = outline.m3660F("67320", outline.m3646T("未匹配到您传入的property参数|property参数不能匹配，"));

    /* renamed from: ap */
    public static final String f3711ap = outline.m3660F("67321", outline.m3646T("context参数为空|context参数不能为空，详见问题连接："));

    /* renamed from: aq */
    public static final String f3712aq = outline.m3660F("67322", outline.m3646T("context参数为空|context参数不能为空，详见问题连接："));

    /* renamed from: ar */
    public static final String f3713ar = outline.m3660F("67340", outline.m3646T("startLevel接口调用非法。|当前处于非Game场景中，不能使用Game相关接口，详见问题连接："));

    /* renamed from: as */
    public static final String f3714as = outline.m3660F("67340", outline.m3646T("finishLevel接口调用非法。|当前处于非Game场景中，不能使用Game相关接口，详见问题连接："));

    /* renamed from: at */
    public static final String f3715at = outline.m3660F("67340", outline.m3646T("failLevel接口调用非法。|当前处于非Game场景中，不能使用Game相关接口，详见问题连接："));

    /* renamed from: au */
    public static final String f3716au = outline.m3660F("67340", outline.m3646T("pay接口调用非法。|当前处于非Game场景中，不能使用Game相关接口，详见问题连接："));

    /* renamed from: av */
    public static final String f3717av = outline.m3660F("67340", outline.m3646T("exchange接口调用非法。|当前处于非Game场景中，不能使用Game相关接口，详见问题连接："));

    /* renamed from: aw */
    public static final String f3718aw = outline.m3660F("67340", outline.m3646T("buy接口调用非法。|当前处于非Game场景中，不能使用Game相关接口，详见问题连接："));

    /* renamed from: ax */
    public static final String f3719ax = outline.m3660F("67340", outline.m3646T("use接口调用非法。|当前处于非Game场景中，不能使用Game相关接口，详见问题连接："));

    /* renamed from: ay */
    public static final String f3720ay = outline.m3660F("67340", outline.m3646T("bonus接口调用非法。|当前处于非Game场景中，不能使用Game相关接口，详见问题连接："));

    /* renamed from: az */
    public static final String f3721az = outline.m3660F("67340", outline.m3646T("onAppResume接口调用非法。|当前处于非Game场景中，不能使用Game相关接口，详见问题连接："));

    /* renamed from: aA */
    public static final String f3673aA = outline.m3660F("67340", outline.m3646T("onAppPause接口调用非法。|当前处于非Game场景中，不能使用Game相关接口，详见问题连接："));

    /* renamed from: aB */
    public static final String f3674aB = outline.m3660F("67341", outline.m3646T("level参数为空|level参数不能为空，详见问题连接："));

    /* renamed from: aC */
    public static final String f3675aC = outline.m3660F("67341", outline.m3646T("level参数超出64 chars|level参数不能超出64 chars，详见问题连接："));

    /* renamed from: aD */
    public static final String f3676aD = outline.m3660F("67341", outline.m3646T("level参数为空|level参数不能为空，详见问题连接："));

    /* renamed from: aE */
    public static final String f3677aE = outline.m3660F("67341", outline.m3646T("level参数超出64 chars|level参数不能超出64 chars，详见问题连接："));

    /* renamed from: aF */
    public static final String f3678aF = outline.m3660F("67341", outline.m3646T("level参数为空|level参数不能为空，详见问题连接："));

    /* renamed from: aG */
    public static final String f3679aG = outline.m3660F("67341", outline.m3646T("level参数超出64 chars|level参数不能超出64 chars，详见问题连接："));

    /* renamed from: aH */
    public static final String f3680aH = outline.m3660F("67342", outline.m3646T("money参数小于0或coin参数小于0|money参数不能小于0或coin参数不能小于0，详见问题链接："));

    /* renamed from: aI */
    public static final String f3681aI = outline.m3660F("67342", outline.m3646T("source参数小于等于0或source参数大于等于100|source参数不能小于等于0或source参数不能大于等于100，详见问题链接："));

    /* renamed from: aJ */
    public static final String f3682aJ = outline.m3660F("67342", outline.m3646T("source参数小于等于0或source参数大于等于100|source参数不能小于等于0或source参数不能大于等于100，详见问题链接："));

    /* renamed from: aK */
    public static final String f3683aK = outline.m3660F("67342", outline.m3646T("money参数小于0或number参数小于0或price参数小于0|money参数不能小于0或number参数不能小于0或price参数不能小于0，详见问题链接："));

    /* renamed from: aL */
    public static final String f3684aL = outline.m3660F("67342", outline.m3646T("item参数为空|item参数不能为空，详见问题链接："));

    /* renamed from: aM */
    public static final String f3685aM = outline.m3660F("67343", outline.m3646T("currencyAmount参数小于0或virtualAmount参数小于0|currencyAmount参数不能小于0或virtualAmount参数不能小于0，详见问题链接："));

    /* renamed from: aN */
    public static final String f3686aN = outline.m3660F("67343", outline.m3646T("channel参数小于0或channel参数大于等于100|channel参数不能小于0或channel参数不能大于等于100，详见问题链接："));

    /* renamed from: aO */
    public static final String f3687aO = outline.m3660F("67344", outline.m3646T("item参数为空|item参数不能为空，详见问题链接："));

    /* renamed from: aP */
    public static final String f3688aP = outline.m3660F("67344", outline.m3646T("number参数小于0或price参数小于0|number参数不能小于0或price参数不能小于0，详见问题链接："));

    /* renamed from: aQ */
    public static final String f3689aQ = outline.m3660F("67345", outline.m3646T("coin参数小于0|coin参数不能小于0，详见问题链接："));

    /* renamed from: aR */
    public static final String f3690aR = outline.m3660F("67345", outline.m3646T("source参数小于0或source参数大于等于100|source参数不能小于0或source参数不能大于等于100，详见问题链接："));

    /* renamed from: aS */
    public static final String f3691aS = outline.m3660F("67345", outline.m3646T("item参数为空|item参数不能为空，详见问题链接："));

    /* renamed from: aT */
    public static final String f3692aT = outline.m3660F("67345", outline.m3646T("number参数小于0或price参数小于0|number参数不能小于0或price参数不能小于0，详见问题链接："));

    /* renamed from: aU */
    public static final String f3693aU = outline.m3660F("67345", outline.m3646T("source参数小于0或source参数大于等于100|source参数不能小于0或source参数不能大于等于100，详见问题链接："));

    /* renamed from: aV */
    public static final String f3694aV = outline.m3660F("67346", outline.m3646T("item参数为空|item参数不能为空，详见问题链接："));

    /* renamed from: aW */
    public static final String f3695aW = outline.m3660F("67346", outline.m3646T("number参数小于0或price参数小于0|number参数不能小于0或price参数不能小于0，详见问题链接："));
}
