package com.greyinc.quizapp.service

import android.app.Application
import android.content.Context
import android.util.Log
import com.anythink.banner.api.ATBannerListener
import com.anythink.banner.api.ATBannerView
import com.anythink.core.api.ATAdInfo
import com.anythink.core.api.ATSDK
import com.anythink.core.api.AdError

class MyApp : Application() {

    companion object {
        private var bannerView: ATBannerView? = null

        fun getBannerView(context: Context): ATBannerView? {
            return bannerView ?: run {
                Log.w("TopOn", "BannerView henüz oluşturulmamış.")
                null
            }
        }

        private fun createNewBannerView(context: Context): ATBannerView {
            return ATBannerView(context).apply {
                setPlacementId("n6826a9ba9c7f6")
                setBannerAdListener(object : ATBannerListener {
                    override fun onBannerLoaded() {
                        Log.d("TopOn", "✅ Banner yüklendi")
                    }

                    override fun onBannerFailed(error: AdError?) {
                        Log.e("TopOn", "❌ Banner yüklenemedi: ${error?.code} - ${error?.desc}")
                    }

                    override fun onBannerClicked(adInfo: ATAdInfo?) {
                        Log.d("TopOn", "🔘 Banner tıklandı")
                    }

                    override fun onBannerShow(adInfo: ATAdInfo?) {
                        Log.d("TopOn", "📢 Banner gösterildi")
                    }

                    override fun onBannerClose(adInfo: ATAdInfo?) {
                        Log.d("TopOn", "❎ Banner kapatıldı")
                    }

                    override fun onBannerAutoRefreshed(adInfo: ATAdInfo?) {
                        Log.d("TopOn", "🔄 Banner otomatik yenilendi")
                    }

                    override fun onBannerAutoRefreshFail(error: AdError?) {
                        Log.e("TopOn", "❌ Banner yenilenemedi: ${error?.code} - ${error?.desc}")
                    }
                })
                loadAd()
            }
        }
    }

    override fun onCreate() {
        super.onCreate()

        val appId = "h6826a98cbdd6a"  // Bu AppId kesin doğru mu kontrol edin
        val appKey = "ae0f02b80941fe3fce1cfcbad5cd36efc"  // Bu appKey kesin doğru mu kontrol edin

        ATSDK.setNetworkLogDebug(true)
        ATSDK.init(this, appId, appKey)

        // SDK init synchronous değilse, bannerView oluşturmak için küçük bir delay veya başka bir tetikleme gerekebilir
        bannerView = createNewBannerView(applicationContext)
    }
}
