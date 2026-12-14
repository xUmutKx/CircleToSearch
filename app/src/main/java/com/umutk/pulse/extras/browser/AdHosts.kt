package com.umutk.pulse.extras.browser

// the ad and tracker hosts of Pulse's browser, blocked in Circle to Search's pages
private val AD_HOSTS = setOf(
    "1rx.io", "2mdn.net", "2o7.net", "33across.com", "360yield.com", "3lift.com", "7eer.net", "a-ads.com", "act-on.com", "actnx.com",
    "actonsoftware.com", "ad4game.com", "adacts.com", "adcolony.com", "addapptr.com", "addthis.com", "adform.net", "adgear.com", "adgrx.com",
    "adhigh.net", "adiquity.com", "adjust.com", "adk2x.com", "adkmob.com", "adlegend.com", "adlooxtracking.com", "admitad.com", "admob.com",
    "adnxs.com", "adomik.com", "adoric-om.com", "adotmob.com", "adreactor.com", "adriver.ru", "adroll.com", "ads.linkedin.com", "ads.pinterest.com",
    "adsafeprotected.com", "adsame.com", "adservice.google.com", "adskeeper.co.uk", "adsnative.com", "adsplay.in", "adsrvr.org", "adsupply.com",
    "adswizz.com", "adsymptotic.com", "adtdp.com", "adtech.de", "adtechus.com", "adtelligent.com", "advertising.com", "adx1.com", "adxxx.com",
    "aimtell.com", "akstat.io", "alphonso.tv", "amazon-adsystem.com", "amobee.com", "amplitude.com", "analytics.tiktok.com", "andbeyond.media",
    "appier.io", "appier.net", "applovin.com", "appnext.com", "appnexus.com", "appsflyer.com", "apptimize.com", "apxor.com", "aralego.com",
    "atdmt.com", "atlassolutions.com", "atomex.net", "atwola.com", "auditude.com", "automatad.com", "auxml.com", "bapb.gdn", "bat.bing.com",
    "batmobi.net", "beemray.com", "bfmio.com", "bidswitch.net", "blismedia.com", "bounceexchange.com", "branch.io", "brandreachsys.com",
    "brealtime.com", "brightroll.com", "btrll.com", "btttag.com", "buysellads.com", "carambo.la", "casalemedia.com", "chartbeat.net",
    "chartboost.com", "clarity.ms", "clickability.com", "clicktale.net", "clksite.com", "cnzz.com", "connatix.com", "connect.facebook.net",
    "connectad.io", "connexity.net", "content-ad.net", "contentabc.com", "contentdef.com", "contextweb.com", "coremetrics.com", "cpmstar.com",
    "crazyegg.com", "criteo.com", "criteo.net", "crittercism.com", "crwdcntrl.net", "ctnsnet.com", "datafirst.io", "demandbase.com", "demdex.net",
    "digitru.st", "districtm.io", "districtm.net", "domdex.com", "dotomi.com", "doubleclick.net", "doublepimp.com", "duapps.com", "dynamicyield.com",
    "ensighten.com", "ero-advertising.com", "everesttech.net", "evergage.com", "evyy.net", "exelator.com", "exoclick.com", "fitanalytics.com",
    "flurry.com", "free-counters.co.uk", "fwmrm.net", "fyber.com", "g2afse.com", "gameanalytics.com", "getclicky.com", "getui.com", "go-mpulse.net",
    "go2affise.com", "google-analytics.com", "googleadservices.com", "googlesyndication.com", "googletagmanager.com", "googletagservices.com",
    "hiido.com", "hotjar.com", "hoverr.media", "hyprmx.com", "igexin.com", "impactradius.com", "imrworldwide.com", "inclk.com", "inmobi.com",
    "inmobicdn.net", "inner-active.mobi", "inq.com", "insert.io", "insightexpressai.com", "intellitxt.com", "intentmedia.net", "ironbeast.io",
    "ironsrc.com", "juicyads.com", "justpremium.com", "kameleoon.com", "kameleoon.eu", "keywordblocks.com", "kissmetrics.com", "kochava.com",
    "ksapisrv.com", "ksmobile.com", "leanplum.com", "lemnisk.co", "lgsmartad.com", "liadm.com", "lijit.com", "linkury.com", "liveclicker.net",
    "liveperson.net", "localytics.com", "lpsnmedia.net", "m-pathy.com", "magnetic.com", "marfeel.com", "marinsm.com", "marketo.com", "mathtag.com",
    "measurementapi.com", "media.net", "mediaplex.com", "mediavine.com", "mgid.com", "mirtesen.ru", "mixpanel.com", "mktoresp.com", "mmstat.com",
    "moatads.com", "mobileapptracking.com", "mobvista.com", "moengage.com", "mookie1.com", "mopub.com", "mouseflow.com", "mpstat.us",
    "mtraction.com", "naiadsystems.com", "netcoresmartech.com", "news-subscribe.com", "offerstrack.net", "ojrq.net", "omtrdc.net",
    "online-metrix.net", "onthe.io", "openx.net", "optimizely.com", "optimonk.com", "optimove.net", "outbrain.com", "parsely.com", "perimeterx.net",
    "petametrics.com", "polarmobile.com", "presage.io", "propellerads.com", "pubmatic.com", "pubnative.net", "puserving.com", "pxf.io", "qgr.ph",
    "qualaroo.com", "quantserve.com", "redtrack.io", "reporo.net", "revcontent.com", "rtk.io", "rubiconproject.com", "scorecardresearch.com",
    "segment.com", "segment.io", "sharethrough.com", "singular.net", "skimresources.com", "smaato.com", "smaato.net", "smartadserver.com",
    "smartlook.com", "smi2.net", "smi2.ru", "smrtb.com", "snigelweb.com", "sokrati.com", "solocpm.com", "sonobi.com", "spotad.co",
    "startappservice.com", "stickyadstv.com", "supersonicads.com", "switchadhub.com", "taboola.com", "tapjoy.com", "teads.tv", "tealiumiq.com",
    "technoratimedia.com", "themoneytizer.com", "tlnk.io", "touchcommerce.com", "trafficjunky.net", "treasuredata.com", "tremorhub.com",
    "tribalfusion.com", "tubeadvertising.eu", "tubemogul.com", "tynt.com", "ucweb.com", "umeng.com", "unityads.unity3d.com", "unoadsrv.com",
    "urbanairship.com", "veinteractive.com", "vertamedia.com", "veruta.com", "videoplaza.tv", "vidible.tv", "viglink.com", "vizury.com",
    "voluumtrk.com", "voodoo-ads.io", "voodoo-tech.io", "vrtzads.com", "vungle.com", "w55c.net", "webengage.co", "webengage.com", "webtrekk.net",
    "wshareit.com", "xapads.com", "xpanama.net", "yieldmo.com", "yieldoptimizer.com", "youboranqs01.com", "zapr.in", "zedo.com", "zeotap.com",
    "zog.link",
)

internal fun adHost(host: String?): Boolean {
    if (host.isNullOrEmpty()) return false
    return AD_HOSTS.any { host == it || host.endsWith(".$it") }
}
