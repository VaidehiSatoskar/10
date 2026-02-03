class Pattern{
        public static void main(String[] args){
                int R=4;
                for(int i=1;i<=R;i++){
                        int num=R+1-i;
			int N=num;
                        for(int j=i;j<=R;j++){
                                System.out.print(N + "        ");
                                N+=num;
                        }
                        System.out.println();
                }
        }
}
