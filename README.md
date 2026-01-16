# Calculator
シンプルで使いやすいAndroid計算機アプリです。

<img width="216" height="480" src="https://github.com/user-attachments/assets/135530aa-6c90-425f-96e8-ad7a14734a1e" />

## Features
- 基本的な四則演算（加算、減算、乗算、除算）
- パーセント計算
- プラス/マイナス符号の切り替え
- シンプルで直感的なUI

## Tech Stack
- **言語**: Kotlin 2.0.0
- **UI**: Jetpack Compose (Material 3)
- **アーキテクチャ**: MVVM + Repository
- **依存性注入**: Hilt 2.51.1
- **非同期処理**: Kotlin Coroutines + Flow
- **ビルドツール**: Gradle 8.8.1
- **最小SDK**: Android 7.0 (API 24)
- **ターゲットSDK**: Android 15 (API 35)

## Directory Structure
```
app/src/main/java/com/example/calculator/
├── MainActivity.kt                # エントリーポイント
│
├── application/                   # Application層
│   └── usecase/
│       └── EvaluateExpressionUseCase.kt  # 式評価ユースケース
│
├── core/                          # コア機能
│   ├── config/
│   │   └── CalculatorApplication.kt      # Applicationクラス（Hilt設定）
│   └── di/
│       └── AppModule.kt                  # Hiltモジュール
│
├── data/                          # Data層
│   ├── datasource/               # データソース（API、DBなど）
│   └── repository/                # Repository実装
│
├── domain/                        # Domain層（純粋なビジネスロジック）
│   ├── model/
│   │   ├── Calculator.kt         # 計算機ドメインモデル
│   │   └── Token.kt               # トークン定義
│   ├── repository/                # Repositoryインターフェース
│   └── service/
│       └── ShuntingYard.kt       # 計算エンジン（RPN変換）
│
├── infrastructure/                # Infrastructure層
│
└── presentation/                  # Presentation層
    ├── navigation/                # ナビゲーション
    ├── screen/
    │   └── CalculatorScreen.kt   # メイン画面（Compose）
    ├── ui/                        # UI共通要素
    │   ├── components/            # 再利用可能なUIコンポーネント
    │   │   ├── CalculatorButton.kt
    │   │   └── DisplayArea.kt
    │   └── theme/                 # テーマ設定
    │       ├── Color.kt
    │       ├── Theme.kt
    │       └── Type.kt
    └── viewmodel/
        └── CalculatorViewModel.kt  # ViewModel（StateFlow使用）
```

## Installation

```console
# プロジェクトのクローン
git clone https://github.com/dev-satoshi/Android-Calculator
cd Calculator

# 依存関係の同期（Android Studioで自動実行される場合もあります）
./gradlew build

# デバッグAPKのビルド
./gradlew assembleDebug
```

## Getting Started
```console
# エミュレータの起動（例）
emulator -avd Pixel_6_API_35

# 接続デバイスの確認
adb devices

# デバッグAPKのインストール
./gradlew installDebug
```
