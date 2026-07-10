package gbcorp.c001.vertexaegis.hub.data.model

import androidx.annotation.StringRes
import gbcorp.c001.vertexaegis.hub.R

enum class ProductCategory(@field:StringRes val titleRes: Int) {
    PANTRY(R.string.category_pantry),
    TECH(R.string.category_tech),
    APPAREL(R.string.category_apparel),
    LIVING(R.string.category_living),
    WELLNESS(R.string.category_wellness),
}
